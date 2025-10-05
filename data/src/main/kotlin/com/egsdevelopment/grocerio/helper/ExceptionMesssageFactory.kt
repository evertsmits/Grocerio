package com.egsdevelopment.grocerio.helper

import javax.inject.Inject

class ExceptionMesssageFactory @Inject constructor() {

    private companion object {
        const val EXCEPTION_MESSAGE_SQL_SELECT = "An error occured during quering data:"
        const val EXCEPTION_MESSAGE_SQL_INSERT_ALL =
            "An error occured during inserting multiple data items:"
        const val EXCEPTION_MESSAGE_SQL_UPDATE_FOR_ID =
            "An error occured during updating a single data item:"
    }

    fun getSQLSelectErrorMessageForTag(tag: String, throwable: Throwable): String {
        return "$tag: $EXCEPTION_MESSAGE_SQL_SELECT ${throwable.message}"
    }

    fun getSQLInsertAllErrorMessageForTag(tag: String, throwable: Throwable): String {
        return "$tag: $EXCEPTION_MESSAGE_SQL_INSERT_ALL ${throwable.message}"
    }

    fun getSQLUpdateErrorMessageForTag(tag: String, throwable: Throwable): String {
        return "$tag: $EXCEPTION_MESSAGE_SQL_UPDATE_FOR_ID ${throwable.message}"
    }
}