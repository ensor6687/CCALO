package com.twca.twid.util;

import de.greenrobot.event.EventBus;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final EventBus f204a = EventBus.builder().logNoSubscriberMessages(false).sendNoSubscriberEvent(false).throwSubscriberException(false).build();

    public static void a(Object obj) {
        EventBus eventBus = f204a;
        if (eventBus.isRegistered(obj)) {
            return;
        }
        eventBus.register(obj);
    }
}
