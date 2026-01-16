package com.tajwidmonitor.data.repository

import com.tajwidmonitor.data.api.TajwidApiService
import com.tajwidmonitor.data.model.Message
import com.tajwidmonitor.data.model.SendMessageRequest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ChatRepository @Inject constructor(
    private val apiService: TajwidApiService
) {
    fun getMessages(halaqohId: Long): Flow<Result<List<Message>>> = flow {
        try {
            val response = apiService.getMessages(halaqohId)
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(response.body()?.data ?: emptyList()))
            } else {
                emit(Result.failure(Exception(response.message())))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    fun sendMessage(halaqohId: Long, content: String): Flow<Result<Message>> = flow {
        try {
            val request = SendMessageRequest(content)
            val response = apiService.sendMessage(halaqohId, request)
            if (response.isSuccessful && response.body()?.success == true) {
                val data = response.body()?.data
                if (data != null) {
                    emit(Result.success(data))
                } else {
                     emit(Result.failure(Exception("Empty response data")))
                }
            } else {
                emit(Result.failure(Exception(response.message())))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    fun deleteMessage(messageId: Long, type: String): Flow<Result<Unit>> = flow {
        try {
            val response = apiService.deleteMessage(messageId, type)
            if (response.isSuccessful && response.body()?.success == true) {
                emit(Result.success(Unit))
            } else {
                emit(Result.failure(Exception(response.message())))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
