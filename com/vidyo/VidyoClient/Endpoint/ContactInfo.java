package com.vidyo.VidyoClient.Endpoint;

import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ContactInfo {
    public ArrayList<ContactInfoProperty> emails = new ArrayList<>();
    public ArrayList<String> groups = new ArrayList<>();
    public String handle = "";
    public String id = "";
    public String name = "";
    public String nickname = "";
    public String photo = "";
    public ContactInfoPresenceState presenceState = ContactInfoPresenceState.values()[0];
    public ArrayList<ContactInfoProperty> telephones = new ArrayList<>();
    public long timestamp;

    public enum ContactInfoPresenceState {
        VIDYO_CONTACTINFOPRESENCESTATE_Unavailable,
        VIDYO_CONTACTINFOPRESENCESTATE_DoNotDisturb,
        VIDYO_CONTACTINFOPRESENCESTATE_ExtendedAway,
        VIDYO_CONTACTINFOPRESENCESTATE_Away,
        VIDYO_CONTACTINFOPRESENCESTATE_Available,
        VIDYO_CONTACTINFOPRESENCESTATE_InterestedInChat
    }

    public class ContactInfoProperty {
        public ArrayList<String> types = new ArrayList<>();
        public String value = "";

        public ContactInfoProperty() {
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ContactInfoProperty)) {
                return false;
            }
            ContactInfoProperty contactInfoProperty = (ContactInfoProperty) obj;
            return this.types.equals(contactInfoProperty.types) && this.value.equals(contactInfoProperty.value);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ContactInfo)) {
            return false;
        }
        ContactInfo contactInfo = (ContactInfo) obj;
        return this.emails.equals(contactInfo.emails) && this.groups.equals(contactInfo.groups) && this.handle.equals(contactInfo.handle) && this.id.equals(contactInfo.id) && this.name.equals(contactInfo.name) && this.nickname.equals(contactInfo.nickname) && this.photo.equals(contactInfo.photo) && this.presenceState == contactInfo.presenceState && this.telephones.equals(contactInfo.telephones) && this.timestamp == contactInfo.timestamp;
    }
}
