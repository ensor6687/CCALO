package com.vidyo.VidyoClient.Endpoint;

import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class LoggerCategory {
    public String categoryDescr = "";
    public ArrayList<String> levels = new ArrayList<>();
    public String name = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof LoggerCategory)) {
            return false;
        }
        LoggerCategory loggerCategory = (LoggerCategory) obj;
        return this.categoryDescr.equals(loggerCategory.categoryDescr) && this.levels.equals(loggerCategory.levels) && this.name.equals(loggerCategory.name);
    }
}
