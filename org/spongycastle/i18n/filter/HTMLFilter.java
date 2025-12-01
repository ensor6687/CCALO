package org.spongycastle.i18n.filter;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class HTMLFilter implements Filter {
    @Override // org.spongycastle.i18n.filter.Filter
    public String doFilter(String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        int i = 0;
        while (i < stringBuffer.length()) {
            char cCharAt = stringBuffer.charAt(i);
            if (cCharAt == '\"') {
                stringBuffer.replace(i, i + 1, "&#34");
            } else if (cCharAt == '#') {
                stringBuffer.replace(i, i + 1, "&#35");
            } else if (cCharAt == '+') {
                stringBuffer.replace(i, i + 1, "&#43");
            } else if (cCharAt == '-') {
                stringBuffer.replace(i, i + 1, "&#45");
            } else if (cCharAt == '>') {
                stringBuffer.replace(i, i + 1, "&#62");
            } else if (cCharAt == ';') {
                stringBuffer.replace(i, i + 1, "&#59");
            } else if (cCharAt == '<') {
                stringBuffer.replace(i, i + 1, "&#60");
            } else {
                switch (cCharAt) {
                    case '%':
                        stringBuffer.replace(i, i + 1, "&#37");
                        break;
                    case '&':
                        stringBuffer.replace(i, i + 1, "&#38");
                        break;
                    case '\'':
                        stringBuffer.replace(i, i + 1, "&#39");
                        break;
                    case '(':
                        stringBuffer.replace(i, i + 1, "&#40");
                        break;
                    case ')':
                        stringBuffer.replace(i, i + 1, "&#41");
                        break;
                    default:
                        i -= 3;
                        break;
                }
            }
            i += 4;
        }
        return stringBuffer.toString();
    }

    @Override // org.spongycastle.i18n.filter.Filter
    public String doFilterUrl(String str) {
        return doFilter(str);
    }
}
