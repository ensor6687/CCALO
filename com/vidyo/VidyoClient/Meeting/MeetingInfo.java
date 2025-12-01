package com.vidyo.VidyoClient.Meeting;

import com.vidyo.VidyoClient.MeetingAttendee;
import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class MeetingInfo {
    public boolean isVidyoMeeting;
    public int numOfAttendees;
    public long totalBodyLength;
    public ArrayList<MeetingAttendee> attendees = new ArrayList<>();
    public String body = "";
    public String endDateTime = "";
    public String id = "";
    public String location = "";
    public String ownerEmail = "";
    public String ownerName = "";
    public String startDateTime = "";
    public String subject = "";
    public String vidyoMeetingRoomLink = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof MeetingInfo)) {
            return false;
        }
        MeetingInfo meetingInfo = (MeetingInfo) obj;
        return this.attendees.equals(meetingInfo.attendees) && this.body.equals(meetingInfo.body) && this.endDateTime.equals(meetingInfo.endDateTime) && this.id.equals(meetingInfo.id) && this.isVidyoMeeting == meetingInfo.isVidyoMeeting && this.location.equals(meetingInfo.location) && this.numOfAttendees == meetingInfo.numOfAttendees && this.ownerEmail.equals(meetingInfo.ownerEmail) && this.ownerName.equals(meetingInfo.ownerName) && this.startDateTime.equals(meetingInfo.startDateTime) && this.subject.equals(meetingInfo.subject) && this.totalBodyLength == meetingInfo.totalBodyLength && this.vidyoMeetingRoomLink.equals(meetingInfo.vidyoMeetingRoomLink);
    }
}
