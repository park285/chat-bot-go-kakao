package com.kakao.talk.bubble.leverage.model.content.calendar;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i;
import iq.EnumC2825b;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: CalendarButtonListItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b0\b\u0087\b\u0018\u0000 H2\u00020\u0001:\u0002H%Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fBs\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000e\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b*\u0010+\u001a\u0004\b'\u0010!\"\u0004\b(\u0010)R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b,\u0010-\u0012\u0004\b1\u0010+\u001a\u0004\b.\u0010\u001f\"\u0004\b/\u00100R*\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b2\u0010-\u0012\u0004\b4\u0010+\u001a\u0004\b,\u0010\u001f\"\u0004\b3\u00100R*\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b5\u0010-\u0012\u0004\b7\u0010+\u001a\u0004\b2\u0010\u001f\"\u0004\b6\u00100R*\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b8\u0010-\u0012\u0004\b:\u0010+\u001a\u0004\b8\u0010\u001f\"\u0004\b9\u00100R*\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b;\u0010-\u0012\u0004\b=\u0010+\u001a\u0004\b5\u0010\u001f\"\u0004\b<\u00100R*\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b>\u0010-\u0012\u0004\b@\u0010+\u001a\u0004\b>\u0010\u001f\"\u0004\b?\u00100R*\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010-\u0012\u0004\bB\u0010+\u001a\u0004\b;\u0010\u001f\"\u0004\bA\u00100R*\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010C\u0012\u0004\bG\u0010+\u001a\u0004\b%\u0010D\"\u0004\bE\u0010F¨\u0006I"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarButtonListItem;", "", "", "type", "", "name", "lca", "lci", "lcp", "lcm", "lpc", "lmo", "", "laa", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "k", "(Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarButtonListItem;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "j", "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "i", "setType", "(I)V", "getType$annotations", "()V", "b", "Ljava/lang/String;", "h", "setName", "(Ljava/lang/String;)V", "getName$annotations", "c", "setLca", "getLca$annotations", "d", "setLci", "getLci$annotations", "e", "setLcp", "getLcp$annotations", "f", "setLcm", "getLcm$annotations", "g", "setLpc", "getLpc$annotations", "setLmo", "getLmo$annotations", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setLaa", "(Ljava/lang/Boolean;)V", "getLaa$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CalendarButtonListItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String lca;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String lci;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String lcp;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public String lcm;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public String lpc;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public String lmo;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public Boolean laa;

    /* JADX INFO: compiled from: CalendarButtonListItem.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarButtonListItem$Companion;", "", "<init>", "()V", "TYPE_SERVER_STRING", "", "TYPE_DETAIL_EVENT", "TYPE_EVENT_RESPONSE", "TYPE_MORE_INFO", "TYPE_EVENT_ADD", "TYPE_SHARE", "TYPE_SUBSCRIBE", "TYPE_CHAT", "TYPE_GIFT", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarButtonListItem;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CalendarButtonListItem> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: CalendarButtonListItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/content/calendar/CalendarButtonListItem.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarButtonListItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarButtonListItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarButtonListItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<CalendarButtonListItem> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.content.calendar.CalendarButtonListItem", aVar, 9);
            j0.p("type", true);
            j0.p("name", true);
            j0.p("lca", true);
            j0.p("lci", true);
            j0.p("lcp", true);
            j0.p("lcm", true);
            j0.p("lpc", true);
            j0.p("lmo", true);
            j0.p("laa", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CalendarButtonListItem deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            String str;
            Boolean bool;
            String str2;
            String str3;
            String str4;
            int i;
            String str5;
            String str6;
            String str7;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i2 = 7;
            if (cVarB.i()) {
                iE = cVarB.e(serialDescriptor, 0);
                Y0 y0 = Y0.a;
                String str8 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                String str9 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                String str10 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                String str11 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                String str12 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                String str13 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                str = (String) cVarB.y(serialDescriptor, 7, y0, (Object) null);
                str2 = str13;
                str3 = str12;
                str7 = str10;
                bool = (Boolean) cVarB.y(serialDescriptor, 8, i.a, (Object) null);
                str4 = str11;
                str6 = str9;
                str5 = str8;
                i = 511;
            } else {
                boolean z = true;
                iE = 0;
                String str14 = null;
                Boolean bool2 = null;
                String str15 = null;
                String str16 = null;
                String str17 = null;
                String str18 = null;
                String str19 = null;
                int i3 = 0;
                String str20 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            break;
                        case 0:
                            iE = cVarB.e(serialDescriptor, 0);
                            i3 |= 1;
                            i2 = 7;
                            break;
                        case 1:
                            str17 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str17);
                            i3 |= 2;
                            i2 = 7;
                            break;
                        case 2:
                            str18 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str18);
                            i3 |= 4;
                            i2 = 7;
                            break;
                        case 3:
                            str19 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str19);
                            i3 |= 8;
                            i2 = 7;
                            break;
                        case 4:
                            str20 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str20);
                            i3 |= 16;
                            i2 = 7;
                            break;
                        case 5:
                            str16 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str16);
                            i3 |= 32;
                            i2 = 7;
                            break;
                        case 6:
                            str15 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str15);
                            i3 |= 64;
                            break;
                        case 7:
                            str14 = (String) cVarB.y(serialDescriptor, i2, Y0.a, str14);
                            i3 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        case 8:
                            bool2 = (Boolean) cVarB.y(serialDescriptor, 8, i.a, bool2);
                            i3 |= 256;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                str = str14;
                bool = bool2;
                str2 = str15;
                str3 = str16;
                str4 = str20;
                i = i3;
                str5 = str17;
                str6 = str18;
                str7 = str19;
            }
            int i4 = iE;
            cVarB.c(serialDescriptor);
            return new CalendarButtonListItem(i, i4, str5, str6, str7, str4, str3, str2, str, bool, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, CalendarButtonListItem value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            CalendarButtonListItem.k(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            return new KSerializer[]{X.a, Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(i.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public CalendarButtonListItem() {
        this(0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, 511, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void k(CalendarButtonListItem self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.type != -1) {
            output.l(serialDesc, 0, self.type);
        }
        if (output.o(serialDesc, 1) || self.name != null) {
            output.z(serialDesc, 1, Y0.a, self.name);
        }
        if (output.o(serialDesc, 2) || self.lca != null) {
            output.z(serialDesc, 2, Y0.a, self.lca);
        }
        if (output.o(serialDesc, 3) || self.lci != null) {
            output.z(serialDesc, 3, Y0.a, self.lci);
        }
        if (output.o(serialDesc, 4) || self.lcp != null) {
            output.z(serialDesc, 4, Y0.a, self.lcp);
        }
        if (output.o(serialDesc, 5) || self.lcm != null) {
            output.z(serialDesc, 5, Y0.a, self.lcm);
        }
        if (output.o(serialDesc, 6) || self.lpc != null) {
            output.z(serialDesc, 6, Y0.a, self.lpc);
        }
        if (output.o(serialDesc, 7) || self.lmo != null) {
            output.z(serialDesc, 7, Y0.a, self.lmo);
        }
        if (!output.o(serialDesc, 8) && self.laa == null) {
            return;
        }
        output.z(serialDesc, 8, i.a, self.laa);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getLaa() {
        return this.laa;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLca() {
        return this.lca;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLci() {
        return this.lci;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLcm() {
        return this.lcm;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLcp() {
        return this.lcp;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarButtonListItem)) {
            return false;
        }
        CalendarButtonListItem calendarButtonListItem = (CalendarButtonListItem) other;
        return this.type == calendarButtonListItem.type && Intrinsics.e(this.name, calendarButtonListItem.name) && Intrinsics.e(this.lca, calendarButtonListItem.lca) && Intrinsics.e(this.lci, calendarButtonListItem.lci) && Intrinsics.e(this.lcp, calendarButtonListItem.lcp) && Intrinsics.e(this.lcm, calendarButtonListItem.lcm) && Intrinsics.e(this.lpc, calendarButtonListItem.lpc) && Intrinsics.e(this.lmo, calendarButtonListItem.lmo) && Intrinsics.e(this.laa, calendarButtonListItem.laa);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLmo() {
        return this.lmo;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getLpc() {
        return this.lpc;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.type) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lca;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lci;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lcp;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lcm;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.lpc;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.lmo;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.laa;
        return iHashCode8 + (bool != null ? bool.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public final boolean j() {
        return this.type != -1;
    }

    public String toString() {
        return "CalendarButtonListItem(type=" + this.type + ", name=" + this.name + ", lca=" + this.lca + ", lci=" + this.lci + ", lcp=" + this.lcp + ", lcm=" + this.lcm + ", lpc=" + this.lpc + ", lmo=" + this.lmo + ", laa=" + this.laa + ")";
    }

    public /* synthetic */ CalendarButtonListItem(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, T0 t0) {
        this.type = (i & 1) == 0 ? -1 : i2;
        if ((i & 2) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i & 4) == 0) {
            this.lca = null;
        } else {
            this.lca = str2;
        }
        if ((i & 8) == 0) {
            this.lci = null;
        } else {
            this.lci = str3;
        }
        if ((i & 16) == 0) {
            this.lcp = null;
        } else {
            this.lcp = str4;
        }
        if ((i & 32) == 0) {
            this.lcm = null;
        } else {
            this.lcm = str5;
        }
        if ((i & 64) == 0) {
            this.lpc = null;
        } else {
            this.lpc = str6;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.lmo = null;
        } else {
            this.lmo = str7;
        }
        if ((i & 256) == 0) {
            this.laa = null;
        } else {
            this.laa = bool;
        }
    }

    public CalendarButtonListItem(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool) {
        this.type = i;
        this.name = str;
        this.lca = str2;
        this.lci = str3;
        this.lcp = str4;
        this.lcm = str5;
        this.lpc = str6;
        this.lmo = str7;
        this.laa = bool;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ CalendarButtonListItem(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.Boolean r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r1 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L5
            r2 = -1
        L5:
            r12 = r11 & 2
            r0 = 0
            if (r12 == 0) goto Lb
            r3 = r0
        Lb:
            r12 = r11 & 4
            if (r12 == 0) goto L10
            r4 = r0
        L10:
            r12 = r11 & 8
            if (r12 == 0) goto L15
            r5 = r0
        L15:
            r12 = r11 & 16
            if (r12 == 0) goto L1a
            r6 = r0
        L1a:
            r12 = r11 & 32
            if (r12 == 0) goto L1f
            r7 = r0
        L1f:
            r12 = r11 & 64
            if (r12 == 0) goto L24
            r8 = r0
        L24:
            r12 = r11 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L29
            r9 = r0
        L29:
            r11 = r11 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L38
            r12 = r0
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L42
        L38:
            r12 = r10
            r11 = r9
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L42:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.model.content.calendar.CalendarButtonListItem.<init>(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
