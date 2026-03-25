package com.kakao.talk.db.model.chatlog;

import com.kakao.talk.application.App;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import ry0.EnumC1925a;

/* JADX INFO: compiled from: EmoticonChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0018\b\u0007\u0018\u0000 72\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R(\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\bR$\u0010%\u001a\u00020!2\u0006\u0010\u0017\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$R$\u0010(\u001a\u00020!2\u0006\u0010\u0017\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R$\u0010*\u001a\u00020!2\u0006\u0010\u0017\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b)\u0010$R$\u0010.\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0012R$\u00100\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b&\u0010\u0012R\u0014\u00102\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\bR\u0013\u00104\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b3\u0010\bR\u0013\u00105\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\bR\u0013\u00106\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\b¨\u00069"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/f;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "x0", "", "B", "()Ljava/lang/String;", "", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "h", "A2", "r", "G2", "()Z", "isLongClick", "isThreadDetail", "F2", "(ZZ)V", "value", "i2", "Ljava/lang/String;", "getName", "name", "x2", "talkbackMessage", "y2", "z2", "sound", "", "I", "C2", "()I", "width", "B2", "v2", "height", "D2", "xConVersion", "P2", "Z", "E2", "isEmoticonDemoChatLog", "Q2", "welcome", "p1", "spriteconIconUrl", "w2", "itemCode", "itemResourceId", "kid", "V2", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f extends c {

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int X2 = 8;

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public int width;

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
    public int height;

    /* JADX INFO: renamed from: C2, reason: from kotlin metadata */
    public int xConVersion;

    /* JADX INFO: renamed from: P2, reason: from kotlin metadata */
    public boolean isEmoticonDemoChatLog;

    /* JADX INFO: renamed from: Q2, reason: from kotlin metadata */
    public boolean welcome;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public String name;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public String talkbackMessage;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public String sound;

    /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EmoticonChatLog.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/f$a;", "", "<init>", "()V", "Lorg/json/JSONObject;", "attachment", "LOp/c;", "messageType", "", "a", "(Lorg/json/JSONObject;LOp/c;)Ljava/lang/String;", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EmoticonChatLog.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0308a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[Op.c.values().length];
                try {
                    iArr[Op.c.AnimatedEmoticon.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Op.c.Sticker.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Op.c.AnimatedSticker.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Op.c.AnimatedStickerEx.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Op.c.Spritecon.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0051 A[Catch: Exception -> 0x006e, TryCatch #0 {Exception -> 0x006e, blocks: (B:18:0x0023, B:20:0x0029, B:34:0x0051, B:37:0x0058, B:22:0x002f, B:24:0x0035, B:27:0x003d, B:29:0x0043, B:31:0x0049, B:6:0x0009), top: B:41:0x0009 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String a(org.json.JSONObject r8, Op.c r9) {
            /*
                r7 = this;
                java.lang.String r7 = "url"
                r0 = 0
                if (r8 == 0) goto L4e
                if (r9 != 0) goto L9
                r9 = -1
                goto L11
            L9:
                int[] r1 = com.kakao.talk.db.model.chatlog.f.Companion.C0308a.a     // Catch: java.lang.Exception -> L6e
                int r9 = r9.ordinal()     // Catch: java.lang.Exception -> L6e
                r9 = r1[r9]     // Catch: java.lang.Exception -> L6e
            L11:
                r1 = 1
                java.lang.String r2 = "path"
                if (r9 == r1) goto L2f
                r7 = 2
                if (r9 == r7) goto L23
                r7 = 3
                if (r9 == r7) goto L23
                r7 = 4
                if (r9 == r7) goto L23
                r7 = 5
                if (r9 == r7) goto L23
                goto L4e
            L23:
                boolean r7 = r8.has(r2)     // Catch: java.lang.Exception -> L6e
                if (r7 == 0) goto L4e
                java.lang.String r7 = r8.getString(r2)     // Catch: java.lang.Exception -> L6e
            L2d:
                r1 = r7
                goto L4f
            L2f:
                boolean r9 = r8.has(r7)     // Catch: java.lang.Exception -> L6e
                if (r9 == 0) goto L3a
                java.lang.String r7 = r8.getString(r7)     // Catch: java.lang.Exception -> L6e
                goto L3b
            L3a:
                r7 = r0
            L3b:
                if (r7 == 0) goto L43
                boolean r9 = kotlin.text.StringsKt__StringsKt.z0(r7)     // Catch: java.lang.Exception -> L6e
                if (r9 == 0) goto L2d
            L43:
                boolean r9 = r8.has(r2)     // Catch: java.lang.Exception -> L6e
                if (r9 == 0) goto L2d
                java.lang.String r7 = r8.getString(r2)     // Catch: java.lang.Exception -> L6e
                goto L2d
            L4e:
                r1 = r0
            L4f:
                if (r1 == 0) goto L6e
                boolean r7 = kotlin.text.StringsKt__StringsKt.z0(r1)     // Catch: java.lang.Exception -> L6e
                if (r7 == 0) goto L58
                goto L6e
            L58:
                java.lang.String r7 = "."
                java.lang.String[] r2 = new java.lang.String[]{r7}     // Catch: java.lang.Exception -> L6e
                r5 = 6
                r6 = 0
                r3 = 0
                r4 = 0
                java.util.List r7 = kotlin.text.StringsKt__StringsKt.h1(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L6e
                r8 = 0
                java.lang.Object r7 = r7.get(r8)     // Catch: java.lang.Exception -> L6e
                java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L6e
                return r7
            L6e:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.f.Companion.a(org.json.JSONObject, Op.c):java.lang.String");
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x0055 A[Catch: Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:18:0x0025, B:20:0x002b, B:35:0x0055, B:38:0x005c, B:23:0x0033, B:25:0x0039, B:28:0x0041, B:30:0x0047, B:32:0x004d, B:6:0x000c), top: B:47:0x000c }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String b(org.json.JSONObject r10, Op.c r11) {
            /*
                r9 = this;
                java.lang.String r9 = "url"
                java.lang.String r0 = "_"
                r1 = 1
                r2 = 0
                if (r10 == 0) goto L52
                if (r11 != 0) goto Lc
                r11 = -1
                goto L14
            Lc:
                int[] r3 = com.kakao.talk.db.model.chatlog.f.Companion.C0308a.a     // Catch: java.lang.Exception -> L31
                int r11 = r11.ordinal()     // Catch: java.lang.Exception -> L31
                r11 = r3[r11]     // Catch: java.lang.Exception -> L31
            L14:
                java.lang.String r3 = "path"
                if (r11 == r1) goto L33
                r9 = 2
                if (r11 == r9) goto L25
                r9 = 3
                if (r11 == r9) goto L25
                r9 = 4
                if (r11 == r9) goto L25
                r9 = 5
                if (r11 == r9) goto L25
                goto L52
            L25:
                boolean r9 = r10.has(r3)     // Catch: java.lang.Exception -> L31
                if (r9 == 0) goto L52
                java.lang.String r9 = r10.getString(r3)     // Catch: java.lang.Exception -> L31
            L2f:
                r3 = r9
                goto L53
            L31:
                r10 = r2
                goto L8b
            L33:
                boolean r11 = r10.has(r9)     // Catch: java.lang.Exception -> L31
                if (r11 == 0) goto L3e
                java.lang.String r9 = r10.getString(r9)     // Catch: java.lang.Exception -> L31
                goto L3f
            L3e:
                r9 = r2
            L3f:
                if (r9 == 0) goto L47
                boolean r11 = kotlin.text.StringsKt__StringsKt.z0(r9)     // Catch: java.lang.Exception -> L31
                if (r11 == 0) goto L2f
            L47:
                boolean r11 = r10.has(r3)     // Catch: java.lang.Exception -> L31
                if (r11 == 0) goto L2f
                java.lang.String r9 = r10.getString(r3)     // Catch: java.lang.Exception -> L31
                goto L2f
            L52:
                r3 = r2
            L53:
                if (r3 == 0) goto L9e
                boolean r9 = kotlin.text.StringsKt__StringsKt.z0(r3)     // Catch: java.lang.Exception -> L31
                if (r9 == 0) goto L5c
                goto L9e
            L5c:
                java.lang.String r9 = "."
                java.lang.String[] r4 = new java.lang.String[]{r9}     // Catch: java.lang.Exception -> L31
                r7 = 6
                r8 = 0
                r5 = 0
                r6 = 0
                java.util.List r9 = kotlin.text.StringsKt__StringsKt.h1(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L31
                r10 = 0
                java.lang.Object r10 = r9.get(r10)     // Catch: java.lang.Exception -> L31
                java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Exception -> L31
                java.lang.Object r9 = r9.get(r1)     // Catch: java.lang.Exception -> L8b
                r3 = r9
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Exception -> L8b
                java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L8b
                r7 = 6
                r8 = 0
                r5 = 0
                r6 = 0
                java.util.List r9 = kotlin.text.StringsKt__StringsKt.h1(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L8b
                java.lang.Object r9 = r9.get(r1)     // Catch: java.lang.Exception -> L8b
                java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> L8b
                r2 = r9
            L8b:
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                r9.append(r10)
                r9.append(r0)
                r9.append(r2)
                java.lang.String r9 = r9.toString()
                return r9
            L9e:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.f.Companion.b(org.json.JSONObject, Op.c):java.lang.String");
        }

        public Companion() {
        }
    }

    public final String A2() {
        String strS = iy0.s.S(iy0.s.S(h(), ".webp", ".png", false, 4, (Object) null), ".gif", ".png", false, 4, (Object) null);
        return v() != Op.c.Spritecon ? iy0.s.S(strS, "emot_", "thum_", false, 4, (Object) null) : strS;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String B() {
        String strB = super.B();
        if (strB.length() != 0) {
            return strB;
        }
        String string = App.I.a().getString(2132020619);
        Intrinsics.i(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: B2, reason: from getter */
    public final boolean getWelcome() {
        return this.welcome;
    }

    /* JADX INFO: renamed from: C2, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: D2, reason: from getter */
    public final int getXConVersion() {
        return this.xConVersion;
    }

    /* JADX INFO: renamed from: E2, reason: from getter */
    public final boolean getIsEmoticonDemoChatLog() {
        return this.isEmoticonDemoChatLog;
    }

    public final void F2(boolean isLongClick, boolean isThreadDetail) {
        String strW2;
        if (this.isEmoticonDemoChatLog || (strW2 = w2()) == null || StringsKt__StringsKt.z0(strW2)) {
            return;
        }
        HashMap map = new HashMap();
        if (isLongClick) {
            map.put("at", "lt");
        } else {
            map.put("at", "t");
        }
        map.put("mt", String.valueOf(v().getValue()));
        map.put("et", w2());
        String message = getMessage();
        map.put("wm", (message == null || StringsKt__StringsKt.z0(message)) ? "0" : "1");
        map.put("e", x2());
        map.put("v", isThreadDetail ? "th" : "c");
        EnumC1925a.C002.action(56).f(map).h();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        if (super.B().length() != 0) {
            return super.G0(narrative, maskSpoiler);
        }
        String string = App.I.a().getString(narrative ? 2132021160 : 2132020619);
        Intrinsics.g(string);
        return string;
    }

    public final boolean G2() {
        return super.B().length() > 0;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String h() {
        return super.h() == null ? "" : yM.t.C().getLoader().g(super.h());
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String p1() {
        return super.p1() == null ? "" : yM.t.C().getLoader().g(super.p1());
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String r() {
        String str = this.talkbackMessage;
        return (str == null || StringsKt__StringsKt.z0(str)) ? super.r() : str;
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final String w2() {
        return INSTANCE.a(get_attachmentJson(), v());
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        if (getAttachment() == null) {
            return;
        }
        JSONObject jSONObjectZ1 = z1();
        this.name = jSONObjectZ1 != null ? jSONObjectZ1.optString("name") : null;
        JSONObject jSONObjectZ12 = z1();
        this.talkbackMessage = jSONObjectZ12 != null ? jSONObjectZ12.optString("alt") : null;
        JSONObject jSONObjectZ13 = z1();
        this.sound = jSONObjectZ13 != null ? jSONObjectZ13.optString("sound") : null;
        JSONObject jSONObjectZ14 = z1();
        this.width = jSONObjectZ14 != null ? jSONObjectZ14.optInt("width") : 0;
        JSONObject jSONObjectZ15 = z1();
        this.height = jSONObjectZ15 != null ? jSONObjectZ15.optInt("height") : 0;
        JSONObject jSONObjectZ16 = z1();
        this.xConVersion = jSONObjectZ16 != null ? jSONObjectZ16.optInt("xconVersion", -1) : -1;
        JSONObject jSONObjectZ17 = z1();
        this.isEmoticonDemoChatLog = jSONObjectZ17 != null ? jSONObjectZ17.optBoolean("emoticonDemoChatLog", false) : false;
        JSONObject jSONObjectZ18 = z1();
        this.welcome = jSONObjectZ18 != null ? jSONObjectZ18.optBoolean("welcome", false) : false;
    }

    public final String x2() {
        return INSTANCE.b(get_attachmentJson(), v());
    }

    public final String y2() {
        JSONObject jSONObjectZ1 = z1();
        if (jSONObjectZ1 != null) {
            return jSONObjectZ1.optString("kid");
        }
        return null;
    }

    /* JADX INFO: renamed from: z2, reason: from getter */
    public final String getSound() {
        return this.sound;
    }
}
