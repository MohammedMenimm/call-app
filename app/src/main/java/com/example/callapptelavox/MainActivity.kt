package com.example.callapptelavox

import android.annotation.SuppressLint
import android.content.ComponentName
import android.content.Context
import android.os.Bundle
import android.telecom.PhoneAccount
import android.telecom.PhoneAccountHandle
import android.telecom.TelecomManager
import android.widget.Button
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    private lateinit var callHandler: CallHandler

    @SuppressLint("MissingPermission")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val telecomManager = getSystemService(Context.TELECOM_SERVICE) as TelecomManager
        val componentName = ComponentName(this, MyConnectionService::class.java)

        val phoneAccountHandle = PhoneAccountHandle(componentName, "MyAppCallAccount")

        val phoneAccount = PhoneAccount.builder(phoneAccountHandle, "My App Calls")
            .setCapabilities(PhoneAccount.CAPABILITY_CALL_PROVIDER)
            .build()

        telecomManager.registerPhoneAccount(phoneAccount)

        callHandler = CallHandler(this)

        // Example: start an incoming call
        findViewById<Button>(R.id.btnIncomingCall).setOnClickListener {
            callHandler.startIncomingCall("John Doe")
        }

        // Example: start an outgoing call
        findViewById<Button>(R.id.btnOutgoingCall).setOnClickListener {
            callHandler.startOutgoingCall("1234567890")
        }
    }
}
