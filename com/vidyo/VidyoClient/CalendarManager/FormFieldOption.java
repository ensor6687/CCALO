package com.vidyo.VidyoClient.CalendarManager;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class FormFieldOption {
    public boolean selected;
    public String value = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof FormFieldOption)) {
            return false;
        }
        FormFieldOption formFieldOption = (FormFieldOption) obj;
        return this.selected == formFieldOption.selected && this.value.equals(formFieldOption.value);
    }
}
