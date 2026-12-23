package com.radioactive11.rezo.player

import kotlinx.coroutines.flow.MutableStateFlow

/** While on, nothing that shapes your taste is saved: likes, follows, recent searches. Off again after a restart. */
object PrivateSession {
    val on = MutableStateFlow(false)
}
