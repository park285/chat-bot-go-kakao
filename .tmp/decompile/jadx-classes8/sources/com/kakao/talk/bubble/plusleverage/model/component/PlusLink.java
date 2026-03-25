package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import Py0.c;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import en.d;
import iq.EnumC2825b;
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

/* JADX INFO: compiled from: PlusLink.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b6\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0002#QB\u0097\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\u0093\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010 J\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010 R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b)\u0010*\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b+\u0010$\u0012\u0004\b.\u0010*\u001a\u0004\b,\u0010&\"\u0004\b-\u0010(R*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b/\u0010$\u0012\u0004\b2\u0010*\u001a\u0004\b0\u0010&\"\u0004\b1\u0010(R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010$\u0012\u0004\b5\u0010*\u001a\u0004\b3\u0010&\"\u0004\b4\u0010(R*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b6\u0010$\u0012\u0004\b9\u0010*\u001a\u0004\b7\u0010&\"\u0004\b8\u0010(R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b:\u0010$\u0012\u0004\b<\u0010*\u001a\u0004\b:\u0010&\"\u0004\b;\u0010(R*\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u0010$\u0012\u0004\b>\u0010*\u001a\u0004\b6\u0010&\"\u0004\b=\u0010(R*\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010$\u0012\u0004\b@\u0010*\u001a\u0004\b/\u0010&\"\u0004\b?\u0010(R*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010A\u0012\u0004\bF\u0010*\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER*\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bG\u0010$\u0012\u0004\bI\u0010*\u001a\u0004\b+\u0010&\"\u0004\bH\u0010(R*\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bJ\u0010$\u0012\u0004\bL\u0010*\u001a\u0004\b#\u0010&\"\u0004\bK\u0010(R*\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bM\u0010$\u0012\u0004\bP\u0010*\u001a\u0004\bN\u0010&\"\u0004\bO\u0010(¨\u0006R"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "Len/d;", "", "lca", "lci", "lcp", "lcm", "lpc", "lmo", "lew", "lat", "", "laa", "lad", "la", "li", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "i", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "h", "()Z", "isValid", "g", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "setLca", "(Ljava/lang/String;)V", "getLca$annotations", "()V", "b", "getLci", "setLci", "getLci$annotations", "c", "getLcp", "setLcp", "getLcp$annotations", "getLcm", "setLcm", "getLcm$annotations", "e", "getLpc", "setLpc", "getLpc$annotations", "f", "setLmo", "getLmo$annotations", "setLew", "getLew$annotations", "setLat", "getLat$annotations", "Ljava/lang/Boolean;", "getLaa", "()Ljava/lang/Boolean;", "setLaa", "(Ljava/lang/Boolean;)V", "getLaa$annotations", "j", "setLad", "getLad$annotations", "k", "setLa", "getLa$annotations", "l", "getLi", "setLi", "getLi$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusLink implements d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int m = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String lca;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String lci;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String lcp;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String lcm;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String lpc;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String lmo;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String lew;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String lat;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Boolean laa;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String lad;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public String la;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public String li;

    /* JADX INFO: compiled from: PlusLink.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusLink> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusLink.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusLink.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusLink> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusLink", aVar, 12);
            j0.p("LCA", true);
            j0.p("LCI", true);
            j0.p("LCP", true);
            j0.p("LCM", true);
            j0.p("LPC", true);
            j0.p("LMO", true);
            j0.p("LEW", true);
            j0.p("LAT", true);
            j0.p("LAA", true);
            j0.p("LAD", true);
            j0.p("LA", true);
            j0.p("LI", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusLink deserialize(Decoder decoder) throws UnknownFieldException {
            String str;
            String str2;
            String str3;
            String str4;
            Boolean bool;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            String str11;
            int i;
            String str12;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            String str13 = null;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str14 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                String str15 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                String str16 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                String str17 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                String str18 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                String str19 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                String str20 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                String str21 = (String) cVarB.y(serialDescriptor, 7, y0, (Object) null);
                Boolean bool2 = (Boolean) cVarB.y(serialDescriptor, 8, i.a, (Object) null);
                String str22 = (String) cVarB.y(serialDescriptor, 9, y0, (Object) null);
                String str23 = (String) cVarB.y(serialDescriptor, 10, y0, (Object) null);
                str3 = (String) cVarB.y(serialDescriptor, 11, y0, (Object) null);
                bool = bool2;
                str7 = str23;
                str4 = str22;
                str5 = str21;
                str8 = str20;
                str6 = str19;
                str10 = str17;
                i = 4095;
                str9 = str18;
                str11 = str16;
                str2 = str15;
                str = str14;
            } else {
                boolean z = true;
                int i2 = 0;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                Boolean bool3 = null;
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            str13 = str13;
                            i2 = i2;
                            break;
                        case 0:
                            str13 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str13);
                            i2 |= 1;
                            break;
                        case 1:
                            str12 = str13;
                            str24 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str24);
                            i2 |= 2;
                            str13 = str12;
                            break;
                        case 2:
                            str12 = str13;
                            str33 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str33);
                            i2 |= 4;
                            str13 = str12;
                            break;
                        case 3:
                            str12 = str13;
                            str32 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str32);
                            i2 |= 8;
                            str13 = str12;
                            break;
                        case 4:
                            str12 = str13;
                            str31 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str31);
                            i2 |= 16;
                            str13 = str12;
                            break;
                        case 5:
                            str12 = str13;
                            str28 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str28);
                            i2 |= 32;
                            str13 = str12;
                            break;
                        case 6:
                            str12 = str13;
                            str30 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str30);
                            i2 |= 64;
                            str13 = str12;
                            break;
                        case 7:
                            str12 = str13;
                            str27 = (String) cVarB.y(serialDescriptor, 7, Y0.a, str27);
                            i2 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            str13 = str12;
                            break;
                        case 8:
                            str12 = str13;
                            bool3 = (Boolean) cVarB.y(serialDescriptor, 8, i.a, bool3);
                            i2 |= 256;
                            str13 = str12;
                            break;
                        case 9:
                            str12 = str13;
                            str26 = (String) cVarB.y(serialDescriptor, 9, Y0.a, str26);
                            i2 |= 512;
                            str13 = str12;
                            break;
                        case 10:
                            str29 = (String) cVarB.y(serialDescriptor, 10, Y0.a, str29);
                            i2 |= 1024;
                            str13 = str13;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            str12 = str13;
                            str25 = (String) cVarB.y(serialDescriptor, 11, Y0.a, str25);
                            i2 |= 2048;
                            str13 = str12;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                str = str13;
                str2 = str24;
                str3 = str25;
                str4 = str26;
                bool = bool3;
                str5 = str27;
                str6 = str28;
                str7 = str29;
                str8 = str30;
                str9 = str31;
                str10 = str32;
                str11 = str33;
                i = i2;
            }
            cVarB.c(serialDescriptor);
            return new PlusLink(i, str, str2, str11, str10, str9, str6, str8, str5, bool, str4, str7, str3, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusLink value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusLink.i(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(i.a), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public PlusLink() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, 4095, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void i(PlusLink self, Py0.d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.lca != null) {
            output.z(serialDesc, 0, Y0.a, self.lca);
        }
        if (output.o(serialDesc, 1) || self.lci != null) {
            output.z(serialDesc, 1, Y0.a, self.lci);
        }
        if (output.o(serialDesc, 2) || self.lcp != null) {
            output.z(serialDesc, 2, Y0.a, self.lcp);
        }
        if (output.o(serialDesc, 3) || self.lcm != null) {
            output.z(serialDesc, 3, Y0.a, self.lcm);
        }
        if (output.o(serialDesc, 4) || self.lpc != null) {
            output.z(serialDesc, 4, Y0.a, self.lpc);
        }
        if (output.o(serialDesc, 5) || self.lmo != null) {
            output.z(serialDesc, 5, Y0.a, self.lmo);
        }
        if (output.o(serialDesc, 6) || self.lew != null) {
            output.z(serialDesc, 6, Y0.a, self.lew);
        }
        if (output.o(serialDesc, 7) || self.lat != null) {
            output.z(serialDesc, 7, Y0.a, self.lat);
        }
        if (output.o(serialDesc, 8) || self.laa != null) {
            output.z(serialDesc, 8, i.a, self.laa);
        }
        if (output.o(serialDesc, 9) || self.lad != null) {
            output.z(serialDesc, 9, Y0.a, self.lad);
        }
        if (output.o(serialDesc, 10) || self.la != null) {
            output.z(serialDesc, 10, Y0.a, self.la);
        }
        if (!output.o(serialDesc, 11) && self.li == null) {
            return;
        }
        output.z(serialDesc, 11, Y0.a, self.li);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLa() {
        return this.la;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLad() {
        return this.lad;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLat() {
        return this.lat;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLca() {
        return this.lca;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLew() {
        return this.lew;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLmo() {
        return this.lmo;
    }

    public final boolean g() {
        return Intrinsics.e(this.laa, Boolean.TRUE);
    }

    public final boolean h() {
        String str = this.lca;
        if (str != null && !StringsKt__StringsKt.z0(str)) {
            return true;
        }
        String str2 = this.lci;
        if (str2 != null && !StringsKt__StringsKt.z0(str2)) {
            return true;
        }
        String str3 = this.lcp;
        if (str3 != null && !StringsKt__StringsKt.z0(str3)) {
            return true;
        }
        String str4 = this.lcm;
        if (str4 != null && !StringsKt__StringsKt.z0(str4)) {
            return true;
        }
        String str5 = this.lpc;
        if (str5 != null && !StringsKt__StringsKt.z0(str5)) {
            return true;
        }
        String str6 = this.lmo;
        if (str6 != null && !StringsKt__StringsKt.z0(str6)) {
            return true;
        }
        String str7 = this.lew;
        if (str7 != null && !StringsKt__StringsKt.z0(str7)) {
            return true;
        }
        String str8 = this.lat;
        if (str8 != null && !StringsKt__StringsKt.z0(str8)) {
            return true;
        }
        String str9 = this.lad;
        if (str9 != null && !StringsKt__StringsKt.z0(str9)) {
            return true;
        }
        String str10 = this.la;
        if (str10 != null && !StringsKt__StringsKt.z0(str10)) {
            return true;
        }
        String str11 = this.li;
        return (str11 == null || StringsKt__StringsKt.z0(str11)) ? false : true;
    }

    @Override // en.d
    public boolean isValid() {
        String str = this.lca;
        if (str != null && !StringsKt__StringsKt.z0(str)) {
            return true;
        }
        String str2 = this.la;
        if (str2 != null && !StringsKt__StringsKt.z0(str2)) {
            return true;
        }
        String str3 = this.lmo;
        if (str3 != null && !StringsKt__StringsKt.z0(str3)) {
            return true;
        }
        String str4 = this.lew;
        return (str4 == null || StringsKt__StringsKt.z0(str4)) ? false : true;
    }

    public /* synthetic */ PlusLink(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, T0 t0) {
        if ((i & 1) == 0) {
            this.lca = null;
        } else {
            this.lca = str;
        }
        if ((i & 2) == 0) {
            this.lci = null;
        } else {
            this.lci = str2;
        }
        if ((i & 4) == 0) {
            this.lcp = null;
        } else {
            this.lcp = str3;
        }
        if ((i & 8) == 0) {
            this.lcm = null;
        } else {
            this.lcm = str4;
        }
        if ((i & 16) == 0) {
            this.lpc = null;
        } else {
            this.lpc = str5;
        }
        if ((i & 32) == 0) {
            this.lmo = null;
        } else {
            this.lmo = str6;
        }
        if ((i & 64) == 0) {
            this.lew = null;
        } else {
            this.lew = str7;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.lat = null;
        } else {
            this.lat = str8;
        }
        if ((i & 256) == 0) {
            this.laa = null;
        } else {
            this.laa = bool;
        }
        if ((i & 512) == 0) {
            this.lad = null;
        } else {
            this.lad = str9;
        }
        if ((i & 1024) == 0) {
            this.la = null;
        } else {
            this.la = str10;
        }
        if ((i & 2048) == 0) {
            this.li = null;
        } else {
            this.li = str11;
        }
    }

    public PlusLink(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11) {
        this.lca = str;
        this.lci = str2;
        this.lcp = str3;
        this.lcm = str4;
        this.lpc = str5;
        this.lmo = str6;
        this.lew = str7;
        this.lat = str8;
        this.laa = bool;
        this.lad = str9;
        this.la = str10;
        this.li = str11;
    }

    public /* synthetic */ PlusLink(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str8, (i & 256) != 0 ? null : bool, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11);
    }
}
