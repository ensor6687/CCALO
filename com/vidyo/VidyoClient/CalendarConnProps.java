package com.vidyo.VidyoClient;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class CalendarConnProps {
    public CalendarConnectParamType propType = CalendarConnectParamType.values()[0];
    public String propValue = "";

    public enum CalendarConnectParamType {
        VIDYO_CALENDARCONNECTPARAMTYPE_Unknown,
        VIDYO_CALENDARCONNECTPARAMTYPE_UserId,
        VIDYO_CALENDARCONNECTPARAMTYPE_PasswordToken,
        VIDYO_CALENDARCONNECTPARAMTYPE_Mailbox,
        VIDYO_CALENDARCONNECTPARAMTYPE_ServerAddress
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CalendarConnProps)) {
            return false;
        }
        CalendarConnProps calendarConnProps = (CalendarConnProps) obj;
        return this.propType == calendarConnProps.propType && this.propValue.equals(calendarConnProps.propValue);
    }
}
