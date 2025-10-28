package io.github.fantasmadux.chatmicro.store.enums

enum class MessageStatusType(val messageStatusType: String) {
    SENT("sent"),
    DELIVERED("delivered"),
    READ("read"),
    ERROR("error");
}
