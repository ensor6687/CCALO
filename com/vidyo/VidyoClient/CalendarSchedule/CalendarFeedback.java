package com.vidyo.VidyoClient.CalendarSchedule;

import com.vidyo.VidyoClient.Meeting.Meeting;
import com.vidyo.VidyoClient.Meeting.MeetingActionResult;
import com.vidyo.VidyoClient.Meeting.MeetingInfo;
import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class CalendarFeedback {
    private long objPtr = constructNative();

    private native long constructNative();

    private native void destructNative(long j);

    public abstract void connectResult(Calendar calendar, CalendarCreateCode calendarCreateCode);

    public abstract void disconnected(Calendar calendar, CalendarCreateCode calendarCreateCode);

    public abstract void getCapabilitiesResult(Calendar calendar, ArrayList<CalendarCapabilityKey> arrayList, ArrayList<String> arrayList2);

    public abstract void getMeetingsResult(Calendar calendar, MeetingSearchResult meetingSearchResult, ArrayList<MeetingInfo> arrayList, int i, int i2);

    public abstract void meetingCreatedById(Calendar calendar, Meeting meeting, MeetingActionResult meetingActionResult, String str);

    public abstract void meetingCreatedByService(Calendar calendar, MeetingInfo meetingInfo);

    public abstract void meetingReminder(Calendar calendar, MeetingInfo meetingInfo);

    public abstract void meetingRemovedByService(Calendar calendar, MeetingInfo meetingInfo);

    public abstract void meetingUpdatedByService(Calendar calendar, MeetingInfo meetingInfo);

    public abstract void seriesUpdate(Calendar calendar, MeetingInfo meetingInfo);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    protected void dispose() {
        long j = this.objPtr;
        if (j != 0) {
            destructNative(j);
        }
        this.objPtr = 0L;
    }

    protected void finalize() throws Throwable {
        try {
            dispose();
        } finally {
            super.finalize();
        }
    }
}
