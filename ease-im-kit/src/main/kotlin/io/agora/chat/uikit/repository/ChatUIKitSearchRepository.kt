package io.agora.chat.uikit.repository

import io.agora.chat.uikit.common.ChatClient
import io.agora.chat.uikit.common.ChatContactManager
import io.agora.chat.uikit.common.ChatConversationType
import io.agora.chat.uikit.common.ChatManager
import io.agora.chat.uikit.common.ChatMessage
import io.agora.chat.uikit.common.ChatSearchDirection
import io.agora.chat.uikit.common.ChatSearchScope
import io.agora.chat.uikit.common.extensions.getDisplayInfo
import io.agora.chat.uikit.common.extensions.parse
import io.agora.chat.uikit.common.suspends.searchBlockContact
import io.agora.chat.uikit.common.suspends.searchContact
import io.agora.chat.uikit.common.suspends.searchMessage
import io.agora.chat.uikit.model.ChatUIKitConversation
import io.agora.chat.uikit.model.ChatUIKitUser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ChatUIKitSearchRepository(
    private val chatManager: ChatManager = ChatClient.getInstance().chatManager(),
    private val chatContactManager: ChatContactManager = ChatClient.getInstance().contactManager(),
) {

    companion object {
        private const val TAG = "SearchRep"
    }

    /**
     * Search user from local .
     */
    suspend fun searchUser(query:String):MutableList<ChatUIKitUser> =
        withContext(Dispatchers.IO){
           chatContactManager.searchContact(query)
        }

    /**
     * Search block user from local .
     */
    suspend fun searchBlockUser(query:String):MutableList<ChatUIKitUser> =
        withContext(Dispatchers.IO){
            chatContactManager.searchBlockContact(query)
        }

    /**
     * Search conversation from local .
     */
    suspend fun searchConversation(query:String): List<ChatUIKitConversation> =
        withContext(Dispatchers.IO){
           chatManager.allConversationsBySort.filter {
                   it.getDisplayInfo().name.contains(query) || it.conversationId().contains(query)
               }
               .map { it.parse() }
        }

    /**
     * Search msg from local .
     */
    suspend fun searchMessage(
        keywords:String,
        timeStamp:Long,
        maxCount:Int,
        from:String?,
        direction:ChatSearchDirection,
        chatScope:ChatSearchScope
    ):List<ChatMessage> =
        withContext(Dispatchers.IO){
            chatManager.searchMessage(keywords, timeStamp, maxCount, from, direction,chatScope)
        }

    /**
     * Search conversation msg from local .
     */
    suspend fun searchMessageByConversation(
        conversationId:String,
        keywords:String,
        timeStamp:Long,
        maxCount:Int,
        from:String?,
        direction:ChatSearchDirection,
        chatScope:ChatSearchScope
    ):List<ChatMessage> =
        withContext(Dispatchers.IO){
            chatManager.getConversation(
                conversationId,
                ChatConversationType.Chat,
                true
            ).searchMessage(
                keywords,timeStamp,maxCount,from,direction,chatScope
            )
        }

}
