package com.kakao.talk.bubble.universal.validator;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import android.content.Context;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import iq.EnumC2825b;
import iy0.s;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import un.b;
import xn.f;
import xn.p;
import xn.q;

/* JADX INFO: compiled from: UniversalPublicData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b0\b\u0087\b\u0018\u0000 U2\u00020\u0001:\u00027UBÓ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0017\u0010\u0018BÅ\u0001\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0017\u0010\u001dJ'\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u0004\u0018\u00010\u00042\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0013¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0013¢\u0006\u0004\b,\u0010+J\r\u0010-\u001a\u00020\u0013¢\u0006\u0004\b-\u0010+J\r\u0010.\u001a\u00020\u0013¢\u0006\u0004\b.\u0010+J\r\u0010/\u001a\u00020\u0013¢\u0006\u0004\b/\u0010+J\u0010\u00100\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b2\u00103J\u001a\u00105\u001a\u00020\u00132\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b5\u00106R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u00108\u0012\u0004\b;\u0010<\u001a\u0004\b9\u0010:R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010=\u001a\u0004\b>\u00101R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b?\u0010=\u001a\u0004\b@\u00101R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bA\u0010=\u001a\u0004\bB\u00101R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b>\u0010=\u001a\u0004\bC\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bD\u0010=\u001a\u0004\bE\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bF\u0010=\u001a\u0004\bG\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bG\u0010=\u001a\u0004\b?\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bH\u0010=\u001a\u0004\bF\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\bH\u00101R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bI\u0010=\u001a\u0004\bA\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010=\u001a\u0004\bI\u00101R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b/\u0010=\u001a\u0004\bD\u00101R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010J\u0012\u0004\bL\u0010<\u001a\u0004\b7\u0010KR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010M\u0012\u0004\bP\u0010<\u001a\u0004\bN\u0010OR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010M\u0012\u0004\bR\u0010<\u001a\u0004\bQ\u0010OR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010M\u0012\u0004\bT\u0010<\u001a\u0004\bS\u0010O¨\u0006V"}, d2 = {"Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAuthData;", "A", "", "ME", "VA", "VI", "VW", "VM", "SID", "DID", "SDID", "TDID", "EXT", "VENDOR", "RF", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAdData;", "AD", "", "MOONLY", "LOCK", "ADULT", "<init>", "(Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAuthData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAdData;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/universal/validator/UniversalPublicAuthData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAdData;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "q", "(Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Ljava/lang/String;", "p", "()Z", "o", "n", "l", "m", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAuthData;", "getA", "()Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAuthData;", "getA$annotations", "()V", "Ljava/lang/String;", "e", "c", "j", "d", "getVI", "getVW", "f", "getVM", "g", "h", "i", "k", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAdData;", "()Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAdData;", "getAD$annotations", "Ljava/lang/Boolean;", "getMOONLY", "()Ljava/lang/Boolean;", "getMOONLY$annotations", "getLOCK", "getLOCK$annotations", "getADULT", "getADULT$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalPublicData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final UniversalPublicAuthData A;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String ME;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String VA;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String VI;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String VW;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String VM;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String SID;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String DID;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String SDID;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String TDID;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String EXT;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final String VENDOR;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final String RF;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final UniversalPublicAdData AD;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final Boolean MOONLY;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final Boolean LOCK;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final Boolean ADULT;

    /* JADX INFO: compiled from: UniversalPublicData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UniversalPublicData> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: UniversalPublicData.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/universal/validator/UniversalPublicData.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<UniversalPublicData> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.universal.validator.UniversalPublicData", aVar, 17);
            j0.p("A", true);
            j0.p("ME", true);
            j0.p("VA", true);
            j0.p("VI", true);
            j0.p("VW", true);
            j0.p("VM", true);
            j0.p("SID", true);
            j0.p("DID", true);
            j0.p("SDID", true);
            j0.p("TDID", true);
            j0.p("EXT", true);
            j0.p("VENDOR", true);
            j0.p("RF", true);
            j0.p("AD", true);
            j0.p("MOONLY", true);
            j0.p("LOCK", true);
            j0.p("ADULT", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final UniversalPublicData deserialize(Decoder decoder) throws UnknownFieldException {
            UniversalPublicAuthData universalPublicAuthData;
            Boolean bool;
            Boolean bool2;
            Boolean bool3;
            UniversalPublicAdData universalPublicAdData;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            String str11;
            String str12;
            int i;
            String str13;
            int i2;
            String str14;
            String str15;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            UniversalPublicAdData universalPublicAdData2 = null;
            if (cVarB.i()) {
                UniversalPublicAuthData universalPublicAuthData2 = (UniversalPublicAuthData) cVarB.y(serialDescriptor, 0, q.c, (Object) null);
                Y0 y0 = Y0.a;
                String str16 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                String str17 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                String str18 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                String str19 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                String str20 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                String str21 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                String str22 = (String) cVarB.y(serialDescriptor, 7, y0, (Object) null);
                String str23 = (String) cVarB.y(serialDescriptor, 8, y0, (Object) null);
                String str24 = (String) cVarB.y(serialDescriptor, 9, y0, (Object) null);
                String str25 = (String) cVarB.y(serialDescriptor, 10, y0, (Object) null);
                String str26 = (String) cVarB.y(serialDescriptor, 11, y0, (Object) null);
                String str27 = (String) cVarB.y(serialDescriptor, 12, y0, (Object) null);
                UniversalPublicAdData universalPublicAdData3 = (UniversalPublicAdData) cVarB.y(serialDescriptor, 13, p.c, (Object) null);
                f fVar = f.e;
                Boolean bool4 = (Boolean) cVarB.y(serialDescriptor, 14, fVar, (Object) null);
                bool2 = (Boolean) cVarB.y(serialDescriptor, 15, fVar, (Object) null);
                bool = (Boolean) cVarB.y(serialDescriptor, 16, fVar, (Object) null);
                str9 = str17;
                str8 = str16;
                i = 131071;
                str2 = str26;
                str3 = str25;
                str7 = str24;
                str5 = str22;
                str6 = str21;
                str12 = str20;
                str10 = str18;
                str11 = str19;
                str4 = str23;
                bool3 = bool4;
                universalPublicAdData = universalPublicAdData3;
                str = str27;
                universalPublicAuthData = universalPublicAuthData2;
            } else {
                boolean z = true;
                int i3 = 0;
                Boolean bool5 = null;
                Boolean bool6 = null;
                Boolean bool7 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                UniversalPublicAuthData universalPublicAuthData3 = null;
                String str37 = null;
                String str38 = null;
                String str39 = null;
                while (z) {
                    String str40 = str34;
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            str34 = str40;
                            str35 = str35;
                            i3 = i3;
                            break;
                        case 0:
                            str14 = str35;
                            str15 = str40;
                            universalPublicAuthData3 = (UniversalPublicAuthData) cVarB.y(serialDescriptor, 0, q.c, universalPublicAuthData3);
                            i3 |= 1;
                            str37 = str37;
                            str34 = str15;
                            str35 = str14;
                            break;
                        case 1:
                            str14 = str35;
                            str15 = str40;
                            str37 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str37);
                            i3 |= 2;
                            str38 = str38;
                            str34 = str15;
                            str35 = str14;
                            break;
                        case 2:
                            str14 = str35;
                            str15 = str40;
                            str38 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str38);
                            i3 |= 4;
                            str39 = str39;
                            str34 = str15;
                            str35 = str14;
                            break;
                        case 3:
                            str14 = str35;
                            str15 = str40;
                            str39 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str39);
                            i3 |= 8;
                            str34 = str15;
                            str35 = str14;
                            break;
                        case 4:
                            str14 = str35;
                            str34 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str40);
                            i3 |= 16;
                            str35 = str14;
                            break;
                        case 5:
                            str35 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str35);
                            i3 |= 32;
                            str34 = str40;
                            break;
                        case 6:
                            str13 = str35;
                            str33 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str33);
                            i3 |= 64;
                            str34 = str40;
                            str35 = str13;
                            break;
                        case 7:
                            str13 = str35;
                            str32 = (String) cVarB.y(serialDescriptor, 7, Y0.a, str32);
                            i3 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            str34 = str40;
                            str35 = str13;
                            break;
                        case 8:
                            str13 = str35;
                            str31 = (String) cVarB.y(serialDescriptor, 8, Y0.a, str31);
                            i3 |= 256;
                            str34 = str40;
                            str35 = str13;
                            break;
                        case 9:
                            str13 = str35;
                            str36 = (String) cVarB.y(serialDescriptor, 9, Y0.a, str36);
                            i3 |= 512;
                            str34 = str40;
                            str35 = str13;
                            break;
                        case 10:
                            str13 = str35;
                            str30 = (String) cVarB.y(serialDescriptor, 10, Y0.a, str30);
                            i3 |= 1024;
                            str34 = str40;
                            str35 = str13;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            str13 = str35;
                            str29 = (String) cVarB.y(serialDescriptor, 11, Y0.a, str29);
                            i3 |= 2048;
                            str34 = str40;
                            str35 = str13;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            str13 = str35;
                            str28 = (String) cVarB.y(serialDescriptor, 12, Y0.a, str28);
                            i3 |= 4096;
                            str34 = str40;
                            str35 = str13;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            str13 = str35;
                            universalPublicAdData2 = (UniversalPublicAdData) cVarB.y(serialDescriptor, 13, p.c, universalPublicAdData2);
                            i3 |= 8192;
                            str34 = str40;
                            str35 = str13;
                            break;
                        case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                            str13 = str35;
                            bool7 = (Boolean) cVarB.y(serialDescriptor, 14, f.e, bool7);
                            i3 |= Op.c.DELETED_ALL_CHAT_TYPE;
                            str34 = str40;
                            str35 = str13;
                            break;
                        case 15:
                            str13 = str35;
                            bool6 = (Boolean) cVarB.y(serialDescriptor, 15, f.e, bool6);
                            i2 = Op.c.OPENLINK_ILLEGAL_BLIND;
                            i3 |= i2;
                            str34 = str40;
                            str35 = str13;
                            break;
                        case 16:
                            str13 = str35;
                            bool5 = (Boolean) cVarB.y(serialDescriptor, 16, f.e, bool5);
                            i2 = 65536;
                            i3 |= i2;
                            str34 = str40;
                            str35 = str13;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                universalPublicAuthData = universalPublicAuthData3;
                bool = bool5;
                bool2 = bool6;
                bool3 = bool7;
                universalPublicAdData = universalPublicAdData2;
                str = str28;
                str2 = str29;
                str3 = str30;
                str4 = str31;
                str5 = str32;
                str6 = str33;
                str7 = str36;
                str8 = str37;
                str9 = str38;
                str10 = str39;
                str11 = str34;
                str12 = str35;
                i = i3;
            }
            cVarB.c(serialDescriptor);
            return new UniversalPublicData(i, universalPublicAuthData, str8, str9, str10, str11, str12, str6, str5, str4, str7, str3, str2, str, universalPublicAdData, bool3, bool2, bool, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, UniversalPublicData value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            UniversalPublicData.q(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializerU = Ny0.a.u(q.c);
            Y0 y0 = Y0.a;
            KSerializer<?> kSerializerU2 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU3 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU4 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU5 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU6 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU7 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU8 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU9 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU10 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU11 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU12 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU13 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU14 = Ny0.a.u(p.c);
            f fVar = f.e;
            return new KSerializer[]{kSerializerU, kSerializerU2, kSerializerU3, kSerializerU4, kSerializerU5, kSerializerU6, kSerializerU7, kSerializerU8, kSerializerU9, kSerializerU10, kSerializerU11, kSerializerU12, kSerializerU13, kSerializerU14, Ny0.a.u(fVar), Ny0.a.u(fVar), Ny0.a.u(fVar)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public UniversalPublicData() {
        this((UniversalPublicAuthData) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (UniversalPublicAdData) null, (Boolean) null, (Boolean) null, (Boolean) null, 131071, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void q(UniversalPublicData self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.A != null) {
            output.z(serialDesc, 0, q.c, self.A);
        }
        if (output.o(serialDesc, 1) || self.ME != null) {
            output.z(serialDesc, 1, Y0.a, self.ME);
        }
        if (output.o(serialDesc, 2) || self.VA != null) {
            output.z(serialDesc, 2, Y0.a, self.VA);
        }
        if (output.o(serialDesc, 3) || self.VI != null) {
            output.z(serialDesc, 3, Y0.a, self.VI);
        }
        if (output.o(serialDesc, 4) || self.VW != null) {
            output.z(serialDesc, 4, Y0.a, self.VW);
        }
        if (output.o(serialDesc, 5) || self.VM != null) {
            output.z(serialDesc, 5, Y0.a, self.VM);
        }
        if (output.o(serialDesc, 6) || self.SID != null) {
            output.z(serialDesc, 6, Y0.a, self.SID);
        }
        if (output.o(serialDesc, 7) || self.DID != null) {
            output.z(serialDesc, 7, Y0.a, self.DID);
        }
        if (output.o(serialDesc, 8) || self.SDID != null) {
            output.z(serialDesc, 8, Y0.a, self.SDID);
        }
        if (output.o(serialDesc, 9) || self.TDID != null) {
            output.z(serialDesc, 9, Y0.a, self.TDID);
        }
        if (output.o(serialDesc, 10) || self.EXT != null) {
            output.z(serialDesc, 10, Y0.a, self.EXT);
        }
        if (output.o(serialDesc, 11) || self.VENDOR != null) {
            output.z(serialDesc, 11, Y0.a, self.VENDOR);
        }
        if (output.o(serialDesc, 12) || self.RF != null) {
            output.z(serialDesc, 12, Y0.a, self.RF);
        }
        if (output.o(serialDesc, 13) || self.AD != null) {
            output.z(serialDesc, 13, p.c, self.AD);
        }
        if (output.o(serialDesc, 14) || self.MOONLY != null) {
            output.z(serialDesc, 14, f.e, self.MOONLY);
        }
        if (output.o(serialDesc, 15) || self.LOCK != null) {
            output.z(serialDesc, 15, f.e, self.LOCK);
        }
        if (!output.o(serialDesc, 16) && self.ADULT == null) {
            return;
        }
        output.z(serialDesc, 16, f.e, self.ADULT);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final UniversalPublicAdData getAD() {
        return this.AD;
    }

    public final String b(Context context) {
        String info;
        Intrinsics.j(context, "context");
        UniversalPublicAdData universalPublicAdData = this.AD;
        if (universalPublicAdData == null || (info = universalPublicAdData.getINFO()) == null) {
            return null;
        }
        return s.Y(info, "@", false, 2, (Object) null) ? b.a.e(context, null, StringsKt__StringsKt.T0(info, "@")) : info;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDID() {
        return this.DID;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEXT() {
        return this.EXT;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getME() {
        return this.ME;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalPublicData)) {
            return false;
        }
        UniversalPublicData universalPublicData = (UniversalPublicData) other;
        return Intrinsics.e(this.A, universalPublicData.A) && Intrinsics.e(this.ME, universalPublicData.ME) && Intrinsics.e(this.VA, universalPublicData.VA) && Intrinsics.e(this.VI, universalPublicData.VI) && Intrinsics.e(this.VW, universalPublicData.VW) && Intrinsics.e(this.VM, universalPublicData.VM) && Intrinsics.e(this.SID, universalPublicData.SID) && Intrinsics.e(this.DID, universalPublicData.DID) && Intrinsics.e(this.SDID, universalPublicData.SDID) && Intrinsics.e(this.TDID, universalPublicData.TDID) && Intrinsics.e(this.EXT, universalPublicData.EXT) && Intrinsics.e(this.VENDOR, universalPublicData.VENDOR) && Intrinsics.e(this.RF, universalPublicData.RF) && Intrinsics.e(this.AD, universalPublicData.AD) && Intrinsics.e(this.MOONLY, universalPublicData.MOONLY) && Intrinsics.e(this.LOCK, universalPublicData.LOCK) && Intrinsics.e(this.ADULT, universalPublicData.ADULT);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getRF() {
        return this.RF;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSDID() {
        return this.SDID;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSID() {
        return this.SID;
    }

    public int hashCode() {
        UniversalPublicAuthData universalPublicAuthData = this.A;
        int iHashCode = (universalPublicAuthData == null ? 0 : universalPublicAuthData.hashCode()) * 31;
        String str = this.ME;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.VA;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.VI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.VW;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.VM;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.SID;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.DID;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.SDID;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.TDID;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.EXT;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.VENDOR;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.RF;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        UniversalPublicAdData universalPublicAdData = this.AD;
        int iHashCode14 = (iHashCode13 + (universalPublicAdData == null ? 0 : universalPublicAdData.hashCode())) * 31;
        Boolean bool = this.MOONLY;
        int iHashCode15 = (iHashCode14 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LOCK;
        int iHashCode16 = (iHashCode15 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.ADULT;
        return iHashCode16 + (bool3 != null ? bool3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTDID() {
        return this.TDID;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getVA() {
        return this.VA;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getVENDOR() {
        return this.VENDOR;
    }

    public final boolean l() {
        return Intrinsics.e(this.ADULT, Boolean.TRUE);
    }

    public final boolean m() {
        UniversalPublicAuthData universalPublicAuthData = this.A;
        String code = universalPublicAuthData != null ? universalPublicAuthData.getCode() : null;
        return !(code == null || StringsKt__StringsKt.z0(code));
    }

    public final boolean n() {
        return Intrinsics.e(this.LOCK, Boolean.TRUE);
    }

    public final boolean o() {
        return Intrinsics.e(this.MOONLY, Boolean.TRUE);
    }

    public final boolean p() {
        UniversalPublicAdData universalPublicAdData = this.AD;
        if (universalPublicAdData != null) {
            return Intrinsics.e(universalPublicAdData.getADM(), Boolean.TRUE);
        }
        return false;
    }

    public String toString() {
        return "UniversalPublicData(A=" + this.A + ", ME=" + this.ME + ", VA=" + this.VA + ", VI=" + this.VI + ", VW=" + this.VW + ", VM=" + this.VM + ", SID=" + this.SID + ", DID=" + this.DID + ", SDID=" + this.SDID + ", TDID=" + this.TDID + ", EXT=" + this.EXT + ", VENDOR=" + this.VENDOR + ", RF=" + this.RF + ", AD=" + this.AD + ", MOONLY=" + this.MOONLY + ", LOCK=" + this.LOCK + ", ADULT=" + this.ADULT + ")";
    }

    public /* synthetic */ UniversalPublicData(int i, UniversalPublicAuthData universalPublicAuthData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, UniversalPublicAdData universalPublicAdData, Boolean bool, Boolean bool2, Boolean bool3, T0 t0) {
        if ((i & 1) == 0) {
            this.A = null;
        } else {
            this.A = universalPublicAuthData;
        }
        if ((i & 2) == 0) {
            this.ME = null;
        } else {
            this.ME = str;
        }
        if ((i & 4) == 0) {
            this.VA = null;
        } else {
            this.VA = str2;
        }
        if ((i & 8) == 0) {
            this.VI = null;
        } else {
            this.VI = str3;
        }
        if ((i & 16) == 0) {
            this.VW = null;
        } else {
            this.VW = str4;
        }
        if ((i & 32) == 0) {
            this.VM = null;
        } else {
            this.VM = str5;
        }
        if ((i & 64) == 0) {
            this.SID = null;
        } else {
            this.SID = str6;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.DID = null;
        } else {
            this.DID = str7;
        }
        if ((i & 256) == 0) {
            this.SDID = null;
        } else {
            this.SDID = str8;
        }
        if ((i & 512) == 0) {
            this.TDID = null;
        } else {
            this.TDID = str9;
        }
        if ((i & 1024) == 0) {
            this.EXT = null;
        } else {
            this.EXT = str10;
        }
        if ((i & 2048) == 0) {
            this.VENDOR = null;
        } else {
            this.VENDOR = str11;
        }
        if ((i & 4096) == 0) {
            this.RF = null;
        } else {
            this.RF = str12;
        }
        if ((i & 8192) == 0) {
            this.AD = null;
        } else {
            this.AD = universalPublicAdData;
        }
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.MOONLY = null;
        } else {
            this.MOONLY = bool;
        }
        if ((32768 & i) == 0) {
            this.LOCK = null;
        } else {
            this.LOCK = bool2;
        }
        if ((i & 65536) == 0) {
            this.ADULT = null;
        } else {
            this.ADULT = bool3;
        }
    }

    public UniversalPublicData(UniversalPublicAuthData universalPublicAuthData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, UniversalPublicAdData universalPublicAdData, Boolean bool, Boolean bool2, Boolean bool3) {
        this.A = universalPublicAuthData;
        this.ME = str;
        this.VA = str2;
        this.VI = str3;
        this.VW = str4;
        this.VM = str5;
        this.SID = str6;
        this.DID = str7;
        this.SDID = str8;
        this.TDID = str9;
        this.EXT = str10;
        this.VENDOR = str11;
        this.RF = str12;
        this.AD = universalPublicAdData;
        this.MOONLY = bool;
        this.LOCK = bool2;
        this.ADULT = bool3;
    }

    public /* synthetic */ UniversalPublicData(UniversalPublicAuthData universalPublicAuthData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, UniversalPublicAdData universalPublicAdData, Boolean bool, Boolean bool2, Boolean bool3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : universalPublicAuthData, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11, (i & 4096) != 0 ? null : str12, (i & 8192) != 0 ? null : universalPublicAdData, (i & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? null : bool, (i & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? null : bool2, (i & 65536) != 0 ? null : bool3);
    }
}
