package com.kakao.talk.bubble.leverage.model.content.calendar;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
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

/* JADX INFO: compiled from: CalendarLocation.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u0000 72\u00020\u0001:\u0002!7BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b!\u0010\u001b\"\u0004\b#\u0010$R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010'\u0012\u0004\b+\u0010&\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010*R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010\"\u0012\u0004\b.\u0010&\u001a\u0004\b,\u0010\u001b\"\u0004\b-\u0010$R*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b/\u0010\"\u0012\u0004\b2\u0010&\u001a\u0004\b0\u0010\u001b\"\u0004\b1\u0010$R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b3\u0010\"\u0012\u0004\b6\u0010&\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u0010$¨\u00068"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation;", "", "", "name", "", "cId", "nickName", "latitude", "longitude", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "b", "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getName$annotations", "()V", "I", "getCId", "setCId", "(I)V", "getCId$annotations", "getNickName", "setNickName", "getNickName$annotations", "d", "getLatitude", "setLatitude", "getLatitude$annotations", "e", "getLongitude", "setLongitude", "getLongitude$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CalendarLocation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int cId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String nickName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String latitude;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String longitude;

    /* JADX INFO: compiled from: CalendarLocation.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CalendarLocation> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CalendarLocation.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<CalendarLocation> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.content.calendar.CalendarLocation", aVar, 5);
            j0.p("name", true);
            j0.p("cId", true);
            j0.p("addr", true);
            j0.p("lat", true);
            j0.p("lng", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CalendarLocation deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            int i2;
            String str;
            String str2;
            String str3;
            String str4;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str5 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                int iE = cVarB.e(serialDescriptor, 1);
                String str6 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                String str7 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                str4 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                str3 = str7;
                i = 31;
                str2 = str6;
                i2 = iE;
                str = str5;
            } else {
                boolean z = true;
                int i3 = 0;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                int iE2 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        str8 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str8);
                        i3 |= 1;
                    } else if (iU == 1) {
                        iE2 = cVarB.e(serialDescriptor, 1);
                        i3 |= 2;
                    } else if (iU == 2) {
                        str9 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str9);
                        i3 |= 4;
                    } else if (iU == 3) {
                        str10 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str10);
                        i3 |= 8;
                    } else {
                        if (iU != 4) {
                            throw new UnknownFieldException(iU);
                        }
                        str11 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str11);
                        i3 |= 16;
                    }
                }
                i = i3;
                i2 = iE2;
                str = str8;
                str2 = str9;
                str3 = str10;
                str4 = str11;
            }
            cVarB.c(serialDescriptor);
            return new CalendarLocation(i, str, i2, str2, str3, str4, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, CalendarLocation value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            CalendarLocation.c(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            return new KSerializer[]{Ny0.a.u(y0), X.a, Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public CalendarLocation() {
        this((String) null, 0, (String) null, (String) null, (String) null, 31, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void c(CalendarLocation self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.name != null) {
            output.z(serialDesc, 0, Y0.a, self.name);
        }
        if (output.o(serialDesc, 1) || self.cId != -1) {
            output.l(serialDesc, 1, self.cId);
        }
        if (output.o(serialDesc, 2) || self.nickName != null) {
            output.z(serialDesc, 2, Y0.a, self.nickName);
        }
        if (output.o(serialDesc, 3) || self.latitude != null) {
            output.z(serialDesc, 3, Y0.a, self.latitude);
        }
        if (!output.o(serialDesc, 4) && self.longitude == null) {
            return;
        }
        output.z(serialDesc, 4, Y0.a, self.longitude);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final boolean b() {
        return this.name != null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarLocation)) {
            return false;
        }
        CalendarLocation calendarLocation = (CalendarLocation) other;
        return Intrinsics.e(this.name, calendarLocation.name) && this.cId == calendarLocation.cId && Intrinsics.e(this.nickName, calendarLocation.nickName) && Intrinsics.e(this.latitude, calendarLocation.latitude) && Intrinsics.e(this.longitude, calendarLocation.longitude);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.cId)) * 31;
        String str2 = this.nickName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.latitude;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.longitude;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "CalendarLocation(name=" + this.name + ", cId=" + this.cId + ", nickName=" + this.nickName + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
    }

    public /* synthetic */ CalendarLocation(int i, String str, int i2, String str2, String str3, String str4, T0 t0) {
        if ((i & 1) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i & 2) == 0) {
            this.cId = -1;
        } else {
            this.cId = i2;
        }
        if ((i & 4) == 0) {
            this.nickName = null;
        } else {
            this.nickName = str2;
        }
        if ((i & 8) == 0) {
            this.latitude = null;
        } else {
            this.latitude = str3;
        }
        if ((i & 16) == 0) {
            this.longitude = null;
        } else {
            this.longitude = str4;
        }
    }

    public CalendarLocation(String str, int i, String str2, String str3, String str4) {
        this.name = str;
        this.cId = i;
        this.nickName = str2;
        this.latitude = str3;
        this.longitude = str4;
    }

    public /* synthetic */ CalendarLocation(String str, int i, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4);
    }
}
