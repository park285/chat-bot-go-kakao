package com.kakao.talk.db.model.chatlog;

import IZ.C;
import L00.T1;
import android.annotation.SuppressLint;
import android.text.format.DateUtils;
import com.kakao.talk.application.App;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.module.vox.contract.ICecallManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;
import org.json.JSONArray;
import org.json.JSONObject;
import ry0.C0989d;
import ry0.C2603J0;
import ry0.C2730t;

/* JADX INFO: compiled from: MvoipChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 \"2\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u000eJ)\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\f2\b\b\u0001\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020'*\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010\u000eJ\u000f\u0010.\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0011\u00104\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b3\u0010/R\u0011\u00106\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b5\u0010/R\u0011\u00108\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b7\u0010/¨\u0006:"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/n;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "y2", "()J", "LoN/h;", "z2", "()LoN/h;", "D2", "()Ljava/lang/Long;", "", "E2", "()Ljava/lang/String;", "B", "", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "LSK/d;", "pushType", "", "v2", "(LSK/d;)V", "", "A2", "()I", "K2", "callMessageType", "Lorg/json/JSONObject;", "attachmentJson", "LoN/g;", "x2", "(LoN/h;Lorg/json/JSONObject;LSK/d;)LoN/g;", "resId", "G2", "(I)Ljava/lang/String;", "LnN/a;", "L2", "(LoN/h;)LnN/a;", "chatRoomId", "C2", "(JLoN/h;)Ljava/lang/String;", "B2", "H2", "()Z", "i2", "LoN/h;", "_cecallMessageType", "I2", "isMyChatLog", "F2", "shouldCheckIncoming", "J2", "isRecordingExist", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
@SourceDebugExtension
public final class n extends c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public oN.h _cecallMessageType = oN.h.UNDEFINED;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int y2 = 8;
    public static final r50.a<Long> A2 = new r50.a<>(30);

    /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MvoipChatLog.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/n$a;", "", "<init>", "()V", "Lorg/json/JSONObject;", "attachmentJson", "", "b", "(Lorg/json/JSONObject;)J", "LoN/h;", "c", "(Lorg/json/JSONObject;)LoN/h;", "", "d", "(Lorg/json/JSONObject;)I", "e", "(Lorg/json/JSONObject;)Ljava/lang/Long;", "", "f", "(Lorg/json/JSONObject;)Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit g(Ry0.e eVar) {
            Intrinsics.j(eVar, "$this$Json");
            eVar.j(true);
            return Unit.a;
        }

        public final long b(JSONObject attachmentJson) {
            String strOptString;
            Long lW;
            if (attachmentJson == null || (strOptString = attachmentJson.optString("callId")) == null || (lW = iy0.r.w(strOptString)) == null) {
                return 0L;
            }
            return lW.longValue();
        }

        public final oN.h c(JSONObject attachmentJson) {
            String strOptString;
            oN.h hVarA;
            return (attachmentJson == null || (strOptString = attachmentJson.optString("type")) == null || (hVarA = oN.h.Companion.a(strOptString)) == null) ? oN.h.UNDEFINED : hVarA;
        }

        public final int d(JSONObject attachmentJson) {
            if (attachmentJson != null) {
                return attachmentJson.optInt("duration", 0);
            }
            return 0;
        }

        public final Long e(JSONObject attachmentJson) {
            String strOptString;
            Long lW;
            if (attachmentJson == null || (strOptString = attachmentJson.optString("attemptTime")) == null || (lW = iy0.r.w(strOptString)) == null) {
                return null;
            }
            return Long.valueOf(lW.longValue() * ((long) 1000));
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String f(org.json.JSONObject r6) {
            /*
                r5 = this;
                r5 = 0
                kotlin.Result$Companion r0 = kotlin.Result.D     // Catch: java.lang.Throwable -> L57
                if (r6 == 0) goto L63
                java.lang.String r0 = "recLog"
                org.json.JSONArray r6 = r6.optJSONArray(r0)     // Catch: java.lang.Throwable -> L57
                if (r6 == 0) goto L63
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L57
                if (r6 == 0) goto L63
                hs.k0 r0 = new hs.k0     // Catch: java.lang.Throwable -> L57
                r0.<init>()     // Catch: java.lang.Throwable -> L57
                r1 = 1
                Ry0.b r0 = Ry0.w.b(r5, r0, r1, r5)     // Catch: java.lang.Throwable -> L57
                com.kakao.talk.db.model.chatlog.RecordingLog$Companion r1 = com.kakao.talk.db.model.chatlog.RecordingLog.INSTANCE     // Catch: java.lang.Throwable -> L57
                kotlinx.serialization.KSerializer r1 = r1.serializer()     // Catch: java.lang.Throwable -> L57
                kotlinx.serialization.KSerializer r1 = Ny0.a.h(r1)     // Catch: java.lang.Throwable -> L57
                My0.c r1 = (My0.c) r1     // Catch: java.lang.Throwable -> L57
                java.lang.Object r6 = r0.c(r1, r6)     // Catch: java.lang.Throwable -> L57
                java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L57
                if (r6 == 0) goto L63
                java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Throwable -> L57
                java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L57
            L37:
                boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> L57
                if (r0 == 0) goto L59
                java.lang.Object r0 = r6.next()     // Catch: java.lang.Throwable -> L57
                r1 = r0
                com.kakao.talk.db.model.chatlog.RecordingLog r1 = (com.kakao.talk.db.model.chatlog.RecordingLog) r1     // Catch: java.lang.Throwable -> L57
                long r1 = r1.getUserId()     // Catch: java.lang.Throwable -> L57
                Kp.b r3 = Kp.b.a     // Catch: java.lang.Throwable -> L57
                Rq.b r3 = ry0.C0989d.a(r3)     // Catch: java.lang.Throwable -> L57
                long r3 = r3.getUserId()     // Catch: java.lang.Throwable -> L57
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 != 0) goto L37
                goto L5a
            L57:
                r6 = move-exception
                goto L69
            L59:
                r0 = r5
            L5a:
                com.kakao.talk.db.model.chatlog.RecordingLog r0 = (com.kakao.talk.db.model.chatlog.RecordingLog) r0     // Catch: java.lang.Throwable -> L57
                if (r0 == 0) goto L63
                java.lang.String r6 = r0.getRecordingSessionId()     // Catch: java.lang.Throwable -> L57
                goto L64
            L63:
                r6 = r5
            L64:
                java.lang.Object r6 = kotlin.Result.b(r6)     // Catch: java.lang.Throwable -> L57
                goto L73
            L69:
                kotlin.Result$Companion r0 = kotlin.Result.D
                java.lang.Object r6 = kotlin.ResultKt.a(r6)
                java.lang.Object r6 = kotlin.Result.b(r6)
            L73:
                boolean r0 = kotlin.Result.g(r6)
                if (r0 == 0) goto L7a
                goto L7b
            L7a:
                r5 = r6
            L7b:
                java.lang.String r5 = (java.lang.String) r5
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.n.Companion.f(org.json.JSONObject):java.lang.String");
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: MvoipChatLog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[oN.h.values().length];
            try {
                iArr[oN.h.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[oN.h.V_ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[oN.h.INVITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[oN.h.C_INVITE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[oN.h.V_INVITE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[oN.h.V_C_INVITE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[oN.h.CANCELED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[oN.h.V_CANCELED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[oN.h.NO_ANSWER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[oN.h.V_NO_ANSWER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[oN.h.DENY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[oN.h.V_DENY.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[oN.h.BUSY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[oN.h.V_BUSY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[oN.h.BYE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[oN.h.V_BYE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[oN.h.MAINTENANCE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[oN.h.TRANSFERRED.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[oN.h.V_TRANSFERRED.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[oN.h.UNDEFINED.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            a = iArr;
            int[] iArr2 = new int[nN.a.values().length];
            try {
                iArr2[nN.a.VOICETALK.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[nN.a.FACETALK.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
            b = iArr2;
        }
    }

    public static /* synthetic */ void w2(n nVar, SK.d dVar, int i, Object obj) {
        if ((i & 1) != 0) {
            dVar = SK.d.NONE;
        }
        nVar.v2(dVar);
    }

    public final int A2() {
        return INSTANCE.d(get_attachmentJson());
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: B */
    public String getDisplayMessage() {
        return K2();
    }

    public final String B2() {
        String elapsedTime = DateUtils.formatElapsedTime(A2());
        Intrinsics.i(elapsedTime, "formatElapsedTime(...)");
        return elapsedTime;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String C2(long chatRoomId, oN.h callMessageType) throws NoWhenBranchMatchedException {
        JSONArray jSONArrayOptJSONArray;
        String strG2;
        int i;
        JSONObject jSONObject = get_attachmentJson();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("member")) != null) {
            if (jSONArrayOptJSONArray.length() <= 0) {
                jSONArrayOptJSONArray = null;
            }
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i2 = 0; i2 < length; i2++) {
                    arrayList.add(Long.valueOf(r50.j.d(jSONArrayOptJSONArray.optString(i2), 0L)));
                }
                ArrayList arrayList2 = new ArrayList();
                C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatRoomId);
                if (c2730tD0 != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Number) it.next()).longValue();
                        String strB = O3.q(c2730tD0) ? ls.l.B(c2730tD0.U0(), jLongValue, c2730tD0.getLinkId(), null, 4, null).b() : ls.l.s(c2730tD0.U0(), jLongValue, null, 2, null).b();
                        if (strB.length() == 0) {
                            strB = G2(2132026088);
                        }
                        arrayList2.add(strB);
                    }
                } else {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        long jLongValue2 = ((Number) it2.next()).longValue();
                        Friend friendG = jLongValue2 <= 0 ? null : C0989d.a(Kp.b.a).h(jLongValue2) ? com.kakao.talk.myprofile.data.a.a.g() : C.a.p(jLongValue2);
                        if (friendG == null || (strG2 = friendG.b()) == null) {
                            strG2 = G2(2132026088);
                        }
                        arrayList2.add(strG2);
                    }
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                int i3 = b.b[L2(callMessageType).ordinal()];
                if (i3 == 1) {
                    i = 2132021259;
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = 2132021287;
                }
                String str = String.format(G2(i), Arrays.copyOf(new Object[]{T1.a.b(arrayList2)}, 1));
                Intrinsics.i(str, "format(...)");
                String str2 = StringsKt__StringsKt.z0(str) ? null : str;
                if (str2 != null) {
                    return str2;
                }
            }
        }
        return G2(2132026493);
    }

    public final Long D2() {
        return INSTANCE.e(get_attachmentJson());
    }

    public final String E2() {
        return INSTANCE.f(get_attachmentJson());
    }

    public final boolean F2() {
        if (I2()) {
            return false;
        }
        switch (b.a[z2().ordinal()]) {
            case 3:
            case 4:
            case 5:
            case 6:
                if (!I2()) {
                }
                break;
        }
        return false;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        switch (b.a[z2().ordinal()]) {
            case 3:
            case 4:
                return G2(2132020852);
            case 5:
            case 6:
                return G2(2132020853);
            case 7:
                return G2(I2() ? 2132021271 : 2132021279);
            case 8:
                return G2(I2() ? 2132021270 : 2132021278);
            case 9:
                return G2(I2() ? 2132021283 : 2132021279);
            case 10:
                return G2(I2() ? 2132021282 : 2132021278);
            case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                return G2(I2() ? 2132021283 : 2132021279);
            case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                return G2(I2() ? 2132021282 : 2132021278);
            case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                return G2(I2() ? 2132021283 : 2132021279);
            case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                return G2(I2() ? 2132021282 : 2132021278);
            case 15:
                return G2(2132026551) + " " + B2();
            case 16:
                return G2(2132026550) + " " + B2();
            default:
                return K2();
        }
    }

    public final String G2(int resId) {
        String string = App.I.a().getResources().getString(resId);
        Intrinsics.i(string, "getString(...)");
        return string;
    }

    public final boolean H2() {
        long[] jArr;
        JSONArray jSONArrayOptJSONArray;
        switch (b.a[z2().ordinal()]) {
            case 1:
            case 2:
                JSONObject jSONObject = get_attachmentJson();
                if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("member")) == null) {
                    jArr = new long[0];
                } else {
                    int length = jSONArrayOptJSONArray.length();
                    jArr = new long[length];
                    for (int i = 0; i < length; i++) {
                        jArr[i] = r50.j.d(jSONArrayOptJSONArray.getString(i), 0L);
                    }
                }
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                if (!I2()) {
                }
                break;
        }
        return false;
    }

    public final boolean I2() {
        return getUserId() == C0989d.a(Kp.b.a).getUserId();
    }

    public final boolean J2() {
        String strE2;
        return oN.h.Companion.b(z2()) && (strE2 = E2()) != null && (StringsKt__StringsKt.z0(strE2) ^ true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String K2() throws NoWhenBranchMatchedException {
        oN.h hVarZ2 = z2();
        switch (b.a[hVarZ2.ordinal()]) {
            case 1:
                return C2(getChatRoomId(), hVarZ2);
            case 2:
                return C2(getChatRoomId(), hVarZ2);
            case 3:
            case 4:
                return G2(2132021275);
            case 5:
            case 6:
                return G2(2132021288);
            case 7:
            case 8:
                return G2(I2() ? 2132021269 : 2132021277);
            case 9:
            case 10:
                return G2(I2() ? 2132021284 : 2132021277);
            case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
            case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                return G2(I2() ? 2132021284 : 2132021277);
            case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
            case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                return G2(I2() ? 2132021284 : 2132021277);
            case 15:
                StringBuilder sb = new StringBuilder();
                sb.append(G2(2132026551));
                sb.append(J2() ? "  " : "\n");
                sb.append(B2());
                return sb.toString();
            case 16:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(G2(2132026550));
                sb2.append(J2() ? "  " : "\n");
                sb2.append(B2());
                return sb2.toString();
            case 17:
                return G2(2132021276);
            case 18:
                return G2(2132021285);
            case 19:
                return G2(2132026554);
            case 20:
                return G2(2132026493);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final nN.a L2(oN.h hVar) throws NoWhenBranchMatchedException {
        switch (b.a[hVar.ordinal()]) {
            case 1:
            case 3:
            case 4:
            case 7:
            case 9:
            case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
            case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
            case 15:
            case 17:
            case 18:
            case 20:
                return nN.a.VOICETALK;
            case 2:
            case 5:
            case 6:
            case 8:
            case 10:
            case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
            case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
            case 16:
            case 19:
                return nN.a.FACETALK;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void v2(SK.d pushType) {
        Intrinsics.j(pushType, "pushType");
        yM.t.O().logForDebug("checkIncomingCall()", new Pair[]{TuplesKt.a("pushType", pushType)});
        JSONObject jSONObject = get_attachmentJson();
        if (jSONObject == null || !H2()) {
            return;
        }
        r50.a<Long> aVar = A2;
        if (aVar.contains(Long.valueOf(getId()))) {
            return;
        }
        aVar.add(Long.valueOf(getId()));
        oN.g gVarX2 = x2(z2(), jSONObject, pushType);
        if (gVarX2 != null) {
            ICecallManager.a.a(yM.t.O().getCecallManager(), gVarX2, false, 2, (Object) null);
        }
    }

    public final oN.g x2(oN.h callMessageType, JSONObject attachmentJson, SK.d pushType) {
        Object objB;
        yM.t.O().logForDebug("createCecallIncomingInfo()", new Pair[]{TuplesKt.a("MvoipChatLog", super.toString())});
        try {
            Result.Companion companion = Result.D;
            long chatRoomId = getChatRoomId();
            long jY2 = y2();
            long userId = getUserId();
            List listListOf = kotlin.collections.i.listOf(Long.valueOf(C0989d.a(Kp.b.a).getUserId()));
            nN.a aVarL2 = L2(callMessageType);
            String strOptString = attachmentJson.optString("csIP");
            Intrinsics.i(strOptString, "optString(...)");
            String strOptString2 = attachmentJson.optString("csIP6");
            Intrinsics.i(strOptString2, "optString(...)");
            int iOptInt = attachmentJson.optInt("csPort") + 1;
            String string = attachmentJson.toString();
            Intrinsics.i(string, "toString(...)");
            objB = Result.b(new oN.g(chatRoomId, jY2, userId, listListOf, aVarL2, strOptString, strOptString2, iOptInt, string, pushType));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.g(objB)) {
            objB = null;
        }
        return (oN.g) objB;
    }

    public final long y2() {
        return INSTANCE.b(get_attachmentJson());
    }

    public final oN.h z2() {
        oN.h hVar = this._cecallMessageType;
        return hVar != oN.h.UNDEFINED ? hVar : INSTANCE.c(get_attachmentJson());
    }
}
