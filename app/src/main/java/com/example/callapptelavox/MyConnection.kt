package com.example.callapptelavox

import android.telecom.Connection
import android.telecom.DisconnectCause

class MyConnection : Connection() {

    override fun onAnswer() {
        super.onAnswer()
        setActive() // Gör samtalet “aktivt” för systemet
        // Här kopplar du in ljudström om du vill
    }

    override fun onReject() {
        super.onReject()
        setDisconnected(DisconnectCause(DisconnectCause.REJECTED))
        destroy()
    }

    override fun onDisconnect() {
        super.onDisconnect()
        setDisconnected(DisconnectCause(DisconnectCause.LOCAL))
        destroy()
    }
}
