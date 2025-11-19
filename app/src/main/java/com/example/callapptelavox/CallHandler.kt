package com.example.callapptelavox

import android.Manifest
import android.content.ComponentName
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.telecom.PhoneAccountHandle
import android.telecom.TelecomManager
import androidx.annotation.RequiresPermission
class CallHandler(private val context: Context) {
    private val telecomManager =
        context.getSystemService(Context.TELECOM_SERVICE) as TelecomManager

    private val phoneAccountHandle = PhoneAccountHandle(
        ComponentName(context, MyConnectionService::class.java),
        "MyAppCallAccount"
    )

    fun startIncomingCall(caller: String) {
        val extras = Bundle().apply {
            putParcelable(TelecomManager.EXTRA_INCOMING_CALL_ADDRESS,
                Uri.fromParts("tel", caller, null))
        }
        telecomManager.addNewIncomingCall(phoneAccountHandle, extras)
    }

    @RequiresPermission(Manifest.permission.CALL_PHONE)
    fun startOutgoingCall(calleeNumber: String) {
        val extras = Bundle()
        telecomManager.placeCall(
            Uri.fromParts("tel", calleeNumber, null),
            extras
        )
    }
}
