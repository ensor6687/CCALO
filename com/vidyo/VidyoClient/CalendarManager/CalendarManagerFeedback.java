package com.vidyo.VidyoClient.CalendarManager;

import com.vidyo.VidyoClient.CalendarSchedule.Calendar;
import com.vidyo.VidyoClient.CalendarSchedule.CalendarCreateCode;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class CalendarManagerFeedback {
    private long objPtr = constructNative();

    private native long constructNative();

    public abstract void calendarCreated(CalendarManager calendarManager, Calendar calendar, CalendarCreateCode calendarCreateCode, String str);

    public abstract void calendarDestroyed(CalendarManager calendarManager, CalendarCreateCode calendarCreateCode, String str, String str2);

    public long GetObjectPtr() {
        return this.objPtr;
    }
}
