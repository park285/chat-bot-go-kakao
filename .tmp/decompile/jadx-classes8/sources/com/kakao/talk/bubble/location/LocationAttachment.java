package com.kakao.talk.bubble.location;

import L00.H1;
import My0.o;
import Py0.c;
import Py0.d;
import Qy0.C;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
import Qy0.i0;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LocationAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b9\b\u0007\u0018\u0000 V2\u00020\u0001:\u0002V=B=\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0010B\u0011\b\u0014\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\f\u0010\u0013BO\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\f\u0010\u0018J'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\b¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\b¢\u0006\u0004\b'\u0010#J\r\u0010(\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0014H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0014H\u0016¢\u0006\u0004\b.\u0010/R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b6\u00107\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u00101\u0012\u0004\b:\u00107\u001a\u0004\b8\u00103\"\u0004\b9\u00105R*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b;\u0010<\u0012\u0004\bA\u00107\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bB\u0010<\u0012\u0004\bE\u00107\u001a\u0004\bC\u0010>\"\u0004\bD\u0010@R(\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bF\u0010G\u0012\u0004\bJ\u00107\u001a\u0004\b\t\u0010%\"\u0004\bH\u0010IR(\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bK\u0010L\u0012\u0004\bQ\u00107\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0013\u0010S\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bR\u0010>R\u0011\u0010U\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bT\u0010>¨\u0006W"}, d2 = {"Lcom/kakao/talk/bubble/location/LocationAttachment;", "Landroid/os/Parcelable;", "", "lat", "lng", "", "address", "title", "", "isCurrent", "", "cid", "<init>", "(DDLjava/lang/String;Ljava/lang/String;ZJ)V", "Lorg/json/JSONObject;", "obj", "(Lorg/json/JSONObject;)V", "Landroid/os/Parcel;", "location", "(Landroid/os/Parcel;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IDDLjava/lang/String;Ljava/lang/String;ZJLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "u", "(Lcom/kakao/talk/bubble/location/LocationAttachment;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "includeUrl", "l", "(Z)Ljava/lang/String;", "m", "()Z", "withTitle", "h", "q", "()Lorg/json/JSONObject;", "describeContents", "()I", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "C", "D", "i", "()D", "setLat", "(D)V", "getLat$annotations", "()V", "j", "setLng", "getLng$annotations", "E", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "getAddress$annotations", "F", "getTitle", "setTitle", "getTitle$annotations", "G", "Z", "setCurrent", "(Z)V", "isCurrent$annotations", "H", "J", "b", "()J", "setCid", "(J)V", "getCid$annotations", "k", "message", "c", "daumMapUrl", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocationAttachment implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public double lat;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public double lng;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public String address;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public boolean isCurrent;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public long cid;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int I = 8;

    @JvmField
    public static final Parcelable.Creator<LocationAttachment> CREATOR = new b();

    /* JADX INFO: compiled from: LocationAttachment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/bubble/location/LocationAttachment$Companion;", "", "<init>", "()V", "INVALID_CID", "", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/talk/bubble/location/LocationAttachment;", "serializer", "Lkotlinx/serialization/KSerializer;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<LocationAttachment> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: LocationAttachment.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/location/LocationAttachment.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/location/LocationAttachment;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/location/LocationAttachment;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/location/LocationAttachment;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<LocationAttachment> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.location.LocationAttachment", aVar, 6);
            j0.p("lat", true);
            j0.p("lng", true);
            j0.p("a", false);
            j0.p("t", false);
            j0.p("c", true);
            j0.p("cid", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LocationAttachment deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            boolean zC;
            double d;
            String str;
            String str2;
            double d2;
            long jD;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                double dG = cVarB.G(serialDescriptor, 0);
                double dG2 = cVarB.G(serialDescriptor, 1);
                Y0 y0 = Y0.a;
                String str3 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                str2 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                i = 63;
                zC = cVarB.C(serialDescriptor, 4);
                str = str3;
                d = dG2;
                d2 = dG;
                jD = cVarB.d(serialDescriptor, 5);
            } else {
                double dG3 = 0.0d;
                boolean z = true;
                int i2 = 0;
                double dG4 = 0.0d;
                long jD2 = 0;
                String str4 = null;
                String str5 = null;
                boolean zC2 = false;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            continue;
                        case 0:
                            dG4 = cVarB.G(serialDescriptor, 0);
                            i2 |= 1;
                            continue;
                        case 1:
                            dG3 = cVarB.G(serialDescriptor, 1);
                            i2 |= 2;
                            break;
                        case 2:
                            str4 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str4);
                            i2 |= 4;
                            break;
                        case 3:
                            str5 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str5);
                            i2 |= 8;
                            break;
                        case 4:
                            zC2 = cVarB.C(serialDescriptor, 4);
                            i2 |= 16;
                            break;
                        case 5:
                            jD2 = cVarB.d(serialDescriptor, 5);
                            i2 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i2;
                zC = zC2;
                d = dG3;
                str = str4;
                str2 = str5;
                d2 = dG4;
                jD = jD2;
            }
            cVarB.c(serialDescriptor);
            return new LocationAttachment(i, d2, d, str, str2, zC, jD, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, LocationAttachment value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            LocationAttachment.u(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(y0);
            KSerializer<?> kSerializerU2 = Ny0.a.u(y0);
            C c = C.a;
            return new KSerializer[]{c, c, kSerializerU, kSerializerU2, i.a, i0.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: LocationAttachment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/kakao/talk/bubble/location/LocationAttachment$b", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/talk/bubble/location/LocationAttachment;", "Landroid/os/Parcel;", "in", "a", "(Landroid/os/Parcel;)Lcom/kakao/talk/bubble/location/LocationAttachment;", "", "size", "", "b", "(I)[Lcom/kakao/talk/bubble/location/LocationAttachment;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<LocationAttachment> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LocationAttachment createFromParcel(Parcel in2) {
            Intrinsics.j(in2, "in");
            return new LocationAttachment(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocationAttachment[] newArray(int size) {
            return new LocationAttachment[size];
        }
    }

    public /* synthetic */ LocationAttachment(int i, double d, double d2, String str, String str2, boolean z, long j, T0 t0) {
        if (12 != (i & 12)) {
            E0.b(i, 12, a.a.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.lat = 0.0d;
        } else {
            this.lat = d;
        }
        if ((i & 2) == 0) {
            this.lng = 0.0d;
        } else {
            this.lng = d2;
        }
        this.address = str;
        this.title = str2;
        if ((i & 16) == 0) {
            this.isCurrent = false;
        } else {
            this.isCurrent = z;
        }
        if ((i & 32) == 0) {
            this.cid = -1L;
        } else {
            this.cid = j;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void u(LocationAttachment self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || Double.compare(self.lat, 0.0d) != 0) {
            output.G(serialDesc, 0, self.lat);
        }
        if (output.o(serialDesc, 1) || Double.compare(self.lng, 0.0d) != 0) {
            output.G(serialDesc, 1, self.lng);
        }
        Y0 y0 = Y0.a;
        output.z(serialDesc, 2, y0, self.address);
        output.z(serialDesc, 3, y0, self.title);
        if (output.o(serialDesc, 4) || self.isCurrent) {
            output.m(serialDesc, 4, self.isCurrent);
        }
        if (!output.o(serialDesc, 5) && self.cid == -1) {
            return;
        }
        output.s(serialDesc, 5, self.cid);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getCid() {
        return this.cid;
    }

    public final String c() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(Locale.US, "http://map.daum.net/link/map/%s,%s", Arrays.copyOf(new Object[]{Double.valueOf(this.lat), Double.valueOf(this.lng)}, 2));
        Intrinsics.i(str, "format(...)");
        return str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String h(boolean withTitle) {
        String str;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str2 = String.format(Locale.US, "http://maps.google.com/maps?q=%s", Arrays.copyOf(new Object[]{Uri.encode(this.lat + "," + this.lng)}, 1));
        Intrinsics.i(str2, "format(...)");
        if (!withTitle || (str = this.title) == null || StringsKt__StringsKt.z0(str)) {
            return str2;
        }
        return str2 + Uri.encode("(" + this.title + ")");
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final double getLat() {
        return this.lat;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final double getLng() {
        return this.lng;
    }

    public final String k() {
        return l(true);
    }

    public final String l(boolean includeUrl) {
        String str;
        String str2;
        String str3 = this.title;
        if (str3 == null || StringsKt__StringsKt.z0(str3)) {
            str = this.address;
        } else {
            str = this.title + " (" + this.address + ")";
        }
        if (!includeUrl) {
            return str;
        }
        H1 h1 = H1.a;
        if (h1.t(h1.k(), h1.i(this.lat, this.lng))) {
            str2 = "\n" + c();
        } else {
            str2 = "\n" + h(false);
        }
        return str + str2;
    }

    public final boolean m() {
        return this.cid != -1;
    }

    public final JSONObject q() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!Double.isNaN(this.lat)) {
                jSONObject.put("lat", this.lat);
            }
            if (!Double.isNaN(this.lng)) {
                jSONObject.put("lng", this.lng);
            }
            jSONObject.put("a", this.address);
            jSONObject.put("t", this.title);
            jSONObject.put("c", this.isCurrent);
            if (m()) {
                jSONObject.put("cid", this.cid);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeDouble(this.lat);
        dest.writeDouble(this.lng);
        dest.writeString(this.address);
        dest.writeString(this.title);
        dest.writeByte(this.isCurrent ? (byte) 1 : (byte) 0);
        dest.writeLong(this.cid);
    }

    public LocationAttachment(double d, double d2, String str, String str2, boolean z, long j) {
        this.lat = d;
        this.lng = d2;
        this.address = str;
        this.title = str2;
        this.isCurrent = z;
        this.cid = j;
    }

    public LocationAttachment(JSONObject jSONObject) {
        Intrinsics.j(jSONObject, "obj");
        this.cid = -1L;
        this.lat = jSONObject.optDouble("lat");
        this.lng = jSONObject.optDouble("lng");
        this.address = jSONObject.optString("a");
        this.title = jSONObject.optString("t");
        this.isCurrent = jSONObject.optBoolean("c");
        this.cid = jSONObject.optLong("cid", -1L);
    }

    public LocationAttachment(Parcel parcel) {
        Intrinsics.j(parcel, "location");
        this.cid = -1L;
        this.lat = parcel.readDouble();
        this.lng = parcel.readDouble();
        this.address = parcel.readString();
        this.title = parcel.readString();
        this.isCurrent = parcel.readByte() != 0;
        this.cid = parcel.readLong();
    }
}
