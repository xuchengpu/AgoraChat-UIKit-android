package io.agora.chat.uikit.model

import io.agora.chat.ChatOptions.DataSyncType
import java.io.Serializable

/**
 * Describes the state of an automatic SDK data synchronization task.
 *
 * Subscribe with [eventKey] and `ChatUIKitFlowBus.withStick` to observe the
 * latest state of a specific data type.
 */
class ChatUIKitDataSyncEvent @JvmOverloads constructor(
    val dataSyncType: DataSyncType,
    val state: STATE,
    val errorCode: Int? = null,
) : Serializable {

    enum class STATE {
        STARTED,
        FINISHED,
    }

    companion object {
        private const val EVENT_KEY_PREFIX = "DATA_SYNC"

        /**
         * Returns the independent FlowBus key for the specified sync type.
         */
        @JvmStatic
        fun eventKey(dataSyncType: DataSyncType): String =
            "$EVENT_KEY_PREFIX/${dataSyncType.name}"
    }
}

internal fun DataSyncType?.toUIKitEventType(): ChatUIKitEvent.TYPE? = when (this) {
    DataSyncType.CONVERSATIONS -> ChatUIKitEvent.TYPE.CONVERSATION
    DataSyncType.CONTACTS -> ChatUIKitEvent.TYPE.CONTACT
    DataSyncType.JOINED_GROUPS -> ChatUIKitEvent.TYPE.GROUP
    else -> null
}
