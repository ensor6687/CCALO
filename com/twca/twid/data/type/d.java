package com.twca.twid.data.type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v0 com.twca.twid.data.type.d, still in use, count: 1, list:
  (r3v0 com.twca.twid.data.type.d) from 0x0084: FILLED_NEW_ARRAY 
  (r2v0 com.twca.twid.data.type.d)
  (r3v0 com.twca.twid.data.type.d)
  (r4v0 com.twca.twid.data.type.d)
  (r5v0 com.twca.twid.data.type.d)
  (r6v0 com.twca.twid.data.type.d)
  (r7v0 com.twca.twid.data.type.d)
  (r8v0 com.twca.twid.data.type.d)
  (r9v0 com.twca.twid.data.type.d)
  (r10v0 com.twca.twid.data.type.d)
  (r11v0 com.twca.twid.data.type.d)
  (r12v0 com.twca.twid.data.type.d)
  (r13v0 com.twca.twid.data.type.d)
 A[WRAPPED] elemType: com.twca.twid.data.type.d
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class d implements a {
    NOCERT(0),
    /* JADX INFO: Fake field, exist only in values array */
    PWDOK(1),
    /* JADX INFO: Fake field, exist only in values array */
    APPLIED(2),
    /* JADX INFO: Fake field, exist only in values array */
    ACTIVE(3),
    /* JADX INFO: Fake field, exist only in values array */
    EXPIRING(4),
    /* JADX INFO: Fake field, exist only in values array */
    RENEWED(5),
    REVOKED(6),
    EXPIRED(7),
    DELETED(8),
    LOCKED(9),
    ERASED(10),
    IRREVERSIBLE(11);

    public static final d[] i;

    /* renamed from: a, reason: collision with root package name */
    public final int f193a;

    static {
        d dVar = NOCERT;
        d dVar2 = REVOKED;
        d dVar3 = EXPIRED;
        d dVar4 = DELETED;
        d dVar5 = LOCKED;
        d dVar6 = ERASED;
        d dVar7 = IRREVERSIBLE;
        i = new d[]{dVar, dVar, dVar, dVar, dVar, dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7};
    }

    public d(int i2) {
        this.f193a = i2;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) j.clone();
    }

    @Override // com.twca.twid.data.type.a
    public final int value() {
        return this.f193a;
    }
}
