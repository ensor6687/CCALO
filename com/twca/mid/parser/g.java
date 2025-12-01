package com.twca.mid.parser;

import android.text.TextUtils;
import com.adobe.phonegap.push.PushConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class g extends e<String> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.CharSequence, java.lang.String] */
    @Override // com.twca.mid.parser.e
    public final com.twca.mid.core.c a(String str) throws SAXException, DOMException, IOException {
        try {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(str.getBytes()));
            document.getDocumentElement().normalize();
            Node nodeItem = document.getElementsByTagName("sdk-response").item(0);
            if (nodeItem.getNodeType() == 1) {
                Element element = (Element) nodeItem;
                String textContent = element.getElementsByTagName("return-code").item(0).getTextContent();
                element.getElementsByTagName(PushConstants.CHANNEL_DESCRIPTION).item(0).getTextContent();
                com.twca.mid.core.b.a("tcc parse code: " + textContent);
                if (textContent.equals("00")) {
                    NodeList elementsByTagName = element.getElementsByTagName("info");
                    for (int i = 0; i < elementsByTagName.getLength(); i++) {
                        if ("validation".equals(elementsByTagName.item(i).getAttributes().item(0).getNodeValue())) {
                            ?? textContent2 = elementsByTagName.item(i).getTextContent();
                            com.twca.mid.core.b.a("tcc parse token: " + ((String) textContent2));
                            if (!TextUtils.isEmpty(textContent2)) {
                                this.f77a = textContent2;
                                return com.twca.mid.core.c.SUCCESS;
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            com.twca.mid.core.b.b("parser failed: " + e.toString());
        }
        return com.twca.mid.core.c.AAA_GET_TOKEN_ERR;
    }
}
