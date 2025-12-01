package com.vidyo.VidyoClient.CalendarManager;

import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class FormField {
    public int cols;
    public int maxlength;
    public boolean multiple;
    public int rows;
    public int size;
    public String name = "";
    public ArrayList<FormFieldOption> options = new ArrayList<>();
    public FormFieldType type = FormFieldType.values()[0];
    public String value = "";
    public FormFieldTextWrapMode wrap = FormFieldTextWrapMode.values()[0];

    public boolean equals(Object obj) {
        if (!(obj instanceof FormField)) {
            return false;
        }
        FormField formField = (FormField) obj;
        return this.cols == formField.cols && this.maxlength == formField.maxlength && this.multiple == formField.multiple && this.name.equals(formField.name) && this.options.equals(formField.options) && this.rows == formField.rows && this.size == formField.size && this.type == formField.type && this.value.equals(formField.value) && this.wrap == formField.wrap;
    }
}
