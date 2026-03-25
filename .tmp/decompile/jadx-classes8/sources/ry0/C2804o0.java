package ry0;

import L00.z0;
import MK.a;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: hs.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VField.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0003\b\u0089\u0001\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u0007*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010\u0003J\u0015\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b'\u0010(R$\u0010-\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R$\u00102\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n8F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u0010!R$\u00103\u001a\u00020\n2\u0006\u00103\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u00100\"\u0004\b5\u0010!R$\u0010;\u001a\u00020\r2\u0006\u00106\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0011\u0010=\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b<\u0010\u001eR$\u0010A\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010\u001e\"\u0004\b@\u0010\u001bR$\u0010G\u001a\u00020\u00102\u0006\u0010B\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010K\u001a\u00020\n2\u0006\u0010H\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u00100\"\u0004\bJ\u0010!R$\u0010N\u001a\u00020\u00102\u0006\u0010B\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u0010D\"\u0004\bM\u0010FR$\u0010O\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010\u001e\"\u0004\bQ\u0010\u001bR$\u0010R\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bS\u0010\u001e\"\u0004\bT\u0010\u001bR\u0013\u0010V\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\bU\u0010\u001eR\u0013\u0010X\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\bW\u0010\u001eR\u0013\u0010Z\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\bY\u0010\u001eR$\u0010[\u001a\u00020\u00102\u0006\u0010[\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010D\"\u0004\b\\\u0010FR$\u0010]\u001a\u00020\n2\u0006\u0010]\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u00100\"\u0004\b_\u0010!R$\u0010c\u001a\u00020\n2\u0006\u0010`\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u00100\"\u0004\bb\u0010!R$\u0010d\u001a\u00020\n2\u0006\u0010d\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u00100\"\u0004\bf\u0010!R$\u0010g\u001a\u00020\r2\u0006\u0010g\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u00108\"\u0004\bi\u0010:R$\u0010j\u001a\u00020\r2\u0006\u0010j\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u00108\"\u0004\bl\u0010:R$\u0010p\u001a\u00020\r2\u0006\u0010m\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bn\u00108\"\u0004\bo\u0010:R$\u0010t\u001a\u00020\r2\u0006\u0010q\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u00108\"\u0004\bs\u0010:R$\u0010x\u001a\u00020\r2\u0006\u0010u\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bv\u00108\"\u0004\bw\u0010:R$\u0010|\u001a\u00020\r2\u0006\u0010y\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u00108\"\u0004\b{\u0010:R$\u0010}\u001a\u00020\n2\u0006\u0010}\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b~\u00100\"\u0004\b\u007f\u0010!R'\u0010\u0082\u0001\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0080\u0001\u00100\"\u0005\b\u0081\u0001\u0010!R(\u0010\u0086\u0001\u001a\u00020\n2\u0007\u0010\u0083\u0001\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0084\u0001\u00100\"\u0005\b\u0085\u0001\u0010!R(\u0010\u0089\u0001\u001a\u00020\n2\u0007\u0010\u0083\u0001\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0087\u0001\u00100\"\u0005\b\u0088\u0001\u0010!R(\u0010\u008c\u0001\u001a\u00020\n2\u0007\u0010\u0083\u0001\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008a\u0001\u00100\"\u0005\b\u008b\u0001\u0010!R(\u0010\u008d\u0001\u001a\u00020\n2\u0007\u0010\u008d\u0001\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008e\u0001\u00100\"\u0005\b\u008f\u0001\u0010!R(\u0010\u0093\u0001\u001a\u00020\n2\u0007\u0010\u0090\u0001\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0091\u0001\u00100\"\u0005\b\u0092\u0001\u0010!R(\u0010\u0097\u0001\u001a\u00020\r2\u0007\u0010\u0094\u0001\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0095\u0001\u00108\"\u0005\b\u0096\u0001\u0010:R(\u0010\u009b\u0001\u001a\u00020\n2\u0007\u0010\u0098\u0001\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0099\u0001\u00100\"\u0005\b\u009a\u0001\u0010!R(\u0010\u009f\u0001\u001a\u00020\u00042\u0007\u0010\u009c\u0001\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009d\u0001\u0010\u001e\"\u0005\b\u009e\u0001\u0010\u001bR(\u0010£\u0001\u001a\u00020\n2\u0007\u0010 \u0001\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¡\u0001\u00100\"\u0005\b¢\u0001\u0010!R(\u0010¤\u0001\u001a\u00020\n2\u0007\u0010¤\u0001\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¥\u0001\u00100\"\u0005\b¦\u0001\u0010!R-\u0010«\u0001\u001a\u0004\u0018\u00010\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\r8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001¨\u0006¬\u0001"}, d2 = {"Lhs/o0;", "", "<init>", "()V", "", "key", "value", "", "R", "(Ljava/lang/String;Ljava/lang/String;)V", "", "S", "(Ljava/lang/String;Z)V", "", "P", "(Ljava/lang/String;I)V", "", "Q", "(Ljava/lang/String;J)V", "Lorg/json/JSONObject;", "other", "N", "(Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "B", "(Ljava/lang/String;)Z", "v", "B0", "(Ljava/lang/String;)V", "T", "toString", "()Ljava/lang/String;", "isDecoded", "d0", "(Z)V", "W", "Lhs/c0;", "encodedChatLogData", "a0", "(Lhs/c0;)V", "M", "(Lorg/json/JSONObject;)V", "a", "Lorg/json/JSONObject;", "k", "()Lorg/json/JSONObject;", "jsonObject", "notDecoded", "G", "()Z", "q0", "isNotDecoded", "isSingleDefaultEmoticon", "K", "y0", "encType", "h", "()I", "b0", "(I)V", "encryptType", "j", "fileUri", "path", "m", "f0", "localFilePath", "size", "n", "()J", "g0", "(J)V", "localFilePathSize", "canceled", "i", "c0", "fileDownloadCanceledByUser", "e", "Z", "drawerRestoredVideoSize", "originType", "u", "r0", "subOriginType", "getSubOriginType", "A0", "g", "encodedMessage", "f", "encodedAttachment", "y", "secretInfo", "originalLogId", "s0", "isMine", "F", "m0", "lostChatLogExist", "E", "l0", "isLostChatLogExist", "isLostChatLogBefore", "D", "k0", "isChecksumVerified", "C", "V", "defaultEmoticonsCount", "c", "X", "width", "q", "j0", "localThumbnailWidth", "height", "o", "h0", "localThumbnailHeight", "logicVersion", "p", "i0", "localThumbnailLogic", "statusCode", "z", "setTrailerStatus", "trailerStatus", "pushAlert", "w", "t0", "H", "u0", "isQuickReplyConsumed", "isExpired", "l", "e0", "kageTokenExpired", "d", "Y", "drawerKageTokenExpired", "A", "C0", "warehouseKageTokenExpired", "byHost", "b", "U", "soundPlay", "L", "z0", "isSoundPlayed", "revision", "s", "o0", "modifyRevision", "shown", "J", "x0", "isShownAutoLanding", "text", "r", "n0", "modifyLog", "scrolled", "I", "w0", "isScrolled", "scrapFailed", "x", "v0", "t", "()Ljava/lang/Integer;", "p0", "(Ljava/lang/Integer;)V", "msgTtl", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2804o0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public JSONObject jsonObject = new JSONObject();

    public static final boolean O(String str) {
        return !Intrinsics.e(str, "enc");
    }

    public final boolean A() {
        return this.jsonObject.optBoolean("isWarehouseKageExpired");
    }

    public final void A0(String str) {
        Intrinsics.j(str, "subOriginType");
        R("subtype", str);
    }

    public final synchronized boolean B(String key) {
        return this.jsonObject.has(key);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018 A[Catch: all -> 0x0010, TryCatch #0 {, blocks: (B:4:0x0003, B:7:0x000a, B:13:0x001d, B:11:0x0012, B:12:0x0018), top: B:18:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void B0(java.lang.String r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r2 == 0) goto L18
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto La
            goto L18
        La:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L10 org.json.JSONException -> L12
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L10 org.json.JSONException -> L12
            goto L1d
        L10:
            r2 = move-exception
            goto L21
        L12:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L10
            r0.<init>()     // Catch: java.lang.Throwable -> L10
            goto L1d
        L18:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L10
            r0.<init>()     // Catch: java.lang.Throwable -> L10
        L1d:
            r1.jsonObject = r0     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return
        L21:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2804o0.B0(java.lang.String):void");
    }

    public final int C() {
        return this.jsonObject.optInt("isChecksumVerified", 0);
    }

    public final void C0(boolean z) {
        S("isWarehouseKageExpired", z);
    }

    public final boolean D() {
        return this.jsonObject.optBoolean("isLostChatLogBefore", false);
    }

    public final boolean E() {
        return this.jsonObject.optBoolean("isLostChatLogExist", false);
    }

    public final boolean F() {
        return this.jsonObject.optBoolean("isMine", false);
    }

    public final boolean G() {
        return this.jsonObject.optBoolean("notDecoded", false);
    }

    public final boolean H() {
        return B("quickReplyConsumed");
    }

    public final boolean I() {
        return this.jsonObject.optBoolean("isScrolled", false);
    }

    public final boolean J() {
        return this.jsonObject.optBoolean("isShownAutoLanding", false);
    }

    public final boolean K() {
        return this.jsonObject.optBoolean("isSingleDefaultEmoticon", false);
    }

    public final boolean L() {
        return this.jsonObject.optBoolean("SoundPlay", false);
    }

    public final synchronized void M(JSONObject other) {
        Intrinsics.j(other, "other");
        N(this.jsonObject, other);
    }

    public final void N(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.i(itKeys, "keys(...)");
        for (String str : SequencesKt___SequencesKt.R(SequencesKt__SequencesKt.h(itKeys), new Function1() { // from class: hs.n0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2804o0.O((String) obj));
            }
        })) {
            Object obj = jSONObject2.get(str);
            if (jSONObject.has(str)) {
                Object obj2 = jSONObject.get(str);
                if ((obj2 instanceof JSONObject) && (obj instanceof JSONObject)) {
                    N((JSONObject) obj2, (JSONObject) obj);
                    Unit unit = Unit.a;
                } else {
                    jSONObject.put(str, obj);
                }
            } else {
                jSONObject.put(str, obj);
            }
        }
    }

    public final synchronized void P(String key, int value) {
        try {
            this.jsonObject.put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final synchronized void Q(String key, long value) {
        try {
            this.jsonObject.put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final synchronized void R(String key, String value) {
        try {
            this.jsonObject.put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final synchronized void S(String key, boolean value) {
        try {
            this.jsonObject.put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final synchronized void T(String key) {
        Intrinsics.j(key, "key");
        this.jsonObject.remove(key);
    }

    public final void U(boolean z) {
        S("byHost", z);
    }

    public final void V(int i) {
        P("isChecksumVerified", i);
    }

    public final void W() {
        R("c", z0.n(System.currentTimeMillis()));
    }

    public final void X(int i) {
        P("defaultEmoticonsCount", i);
    }

    public final void Y(boolean z) {
        S("isDrawerKageExpired", z);
    }

    public final void Z(long j) {
        Q("drawerRestoredVideoSize", j);
    }

    public final synchronized void a0(C2780c0 encodedChatLogData) {
        Intrinsics.j(encodedChatLogData, "encodedChatLogData");
        R("encodedMessage", encodedChatLogData.getMessage());
        R("encodedAttachment", encodedChatLogData.getAttachment());
        R("secretInfo", encodedChatLogData.getSecretInfo());
    }

    public final boolean b() {
        return this.jsonObject.optBoolean("byHost");
    }

    public final void b0(int i) {
        P("enc", i);
    }

    public final int c() {
        return this.jsonObject.optInt("defaultEmoticonsCount", 0);
    }

    public final void c0(boolean z) {
        S("fileDownloadCanceledByUser", z);
    }

    public final boolean d() {
        return this.jsonObject.optBoolean("isDrawerKageExpired");
    }

    public final void d0(boolean isDecoded) {
        q0(!isDecoded);
    }

    public final long e() {
        return this.jsonObject.optLong("drawerRestoredVideoSize", 0L);
    }

    public final void e0(boolean z) {
        S("isKageExpired", z);
    }

    public final String f() {
        return this.jsonObject.optString("encodedAttachment", "");
    }

    public final void f0(String str) {
        Intrinsics.j(str, "path");
        R("local_path", str);
    }

    public final String g() {
        return this.jsonObject.optString("encodedMessage", "");
    }

    public final void g0(long j) {
        Q("local_path_size", j);
    }

    public final synchronized int h() {
        return Intrinsics.e(this.jsonObject.optString("enc", ""), "true") ? 1 : this.jsonObject.optInt("enc", 0);
    }

    public final void h0(int i) {
        P("localThumbnailHeight", i);
    }

    public final boolean i() {
        return this.jsonObject.optBoolean("fileDownloadCanceledByUser", false);
    }

    public final void i0(int i) {
        P("localThumbnailLogic", i);
    }

    public final String j() {
        String strOptString = this.jsonObject.optString("fUri", "");
        Intrinsics.i(strOptString, "optString(...)");
        return strOptString;
    }

    public final void j0(int i) {
        P("localThumbnailWidth", i);
    }

    public final synchronized JSONObject k() {
        return this.jsonObject;
    }

    public final void k0(boolean z) {
        S("isLostChatLogBefore", z);
    }

    public final boolean l() {
        return this.jsonObject.optBoolean("isKageExpired");
    }

    public final void l0(boolean z) {
        S("isLostChatLogExist", z);
    }

    public final String m() {
        String strOptString = this.jsonObject.optString("local_path", "");
        Intrinsics.i(strOptString, "optString(...)");
        return strOptString;
    }

    public final void m0(boolean z) {
        S("isMine", z);
    }

    public final long n() {
        return this.jsonObject.optLong("local_path_size", 0L);
    }

    public final void n0(String str) {
        Intrinsics.j(str, "text");
        R("modifyLog", str);
    }

    public final int o() {
        return this.jsonObject.optInt("localThumbnailHeight", 0);
    }

    public final void o0(int i) {
        P("modifyRevision", i);
    }

    public final int p() {
        return this.jsonObject.optInt("localThumbnailLogic", 0);
    }

    public final void p0(Integer num) {
        if (num != null) {
            P("msgTtl", num.intValue());
        }
    }

    public final int q() {
        return this.jsonObject.optInt("localThumbnailWidth", 0);
    }

    public final void q0(boolean z) {
        S("notDecoded", z);
    }

    public final String r() {
        String strOptString = this.jsonObject.optString("modifyLog", "");
        Intrinsics.i(strOptString, "optString(...)");
        return strOptString;
    }

    public final void r0(String str) {
        Intrinsics.j(str, "originType");
        R("origin", str);
    }

    public final int s() {
        return this.jsonObject.optInt("modifyRevision", 0);
    }

    public final void s0(long j) {
        Q("originalLogId", j);
    }

    public final synchronized Integer t() {
        return this.jsonObject.has("msgTtl") ? Integer.valueOf(this.jsonObject.optInt("msgTtl")) : null;
    }

    public final void t0(boolean z) {
        S("pushAlert", z);
    }

    public synchronized String toString() {
        String string;
        string = this.jsonObject.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final String u() {
        String strOptString = this.jsonObject.optString("origin", "");
        Intrinsics.i(strOptString, "optString(...)");
        return strOptString;
    }

    public final void u0(boolean z) {
        S("quickReplyConsumed", z);
    }

    public final long v() {
        return this.jsonObject.optLong("originalLogId", 0L);
    }

    public final void v0(boolean z) {
        S("scrapFailed", z);
    }

    public final boolean w() {
        return this.jsonObject.optBoolean("pushAlert", true);
    }

    public final void w0(boolean z) {
        S("isScrolled", z);
    }

    public final boolean x() {
        return this.jsonObject.optBoolean("scrapFailed", false);
    }

    public final void x0(boolean z) {
        S("isShownAutoLanding", z);
    }

    public final String y() {
        return this.jsonObject.optString("secretInfo", "");
    }

    public final void y0(boolean z) {
        S("isSingleDefaultEmoticon", z);
    }

    public final int z() {
        return this.jsonObject.optInt("trailerStatus", a.UNDEFINED.getValue());
    }

    public final void z0(boolean z) {
        S("SoundPlay", z);
    }
}
