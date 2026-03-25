package com.kakao.talk.drawer.model;

import My0.o;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i;
import Qy0.i0;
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

/* JADX INFO: compiled from: UserInfoResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b'\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002$@Bs\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b$\u0010&R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010%\u0012\u0004\b+\u0010(\u001a\u0004\b*\u0010&R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010%\u0012\u0004\b.\u0010(\u001a\u0004\b-\u0010&R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u00100\u0012\u0004\b1\u0010(\u001a\u0004\b,\u0010\u001eR \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u00102\u0012\u0004\b5\u0010(\u001a\u0004\b3\u00104R\"\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00107\u0012\u0004\b9\u0010(\u001a\u0004\b6\u00108R\"\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00100\u0012\u0004\b:\u0010(\u001a\u0004\b)\u0010\u001eR \u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010%\u0012\u0004\b<\u0010(\u001a\u0004\b;\u0010&R \u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010%\u0012\u0004\b>\u0010(\u001a\u0004\b=\u0010&R\"\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u00100\u0012\u0004\b?\u0010(\u001a\u0004\b/\u0010\u001e¨\u0006A"}, d2 = {"Lcom/kakao/talk/drawer/model/UserInfoResponse;", "", "", "seen0", "", "activated", "suspended", "hold", "", "downloadBaseUrl", "", "subscriptionStatusUpdatedAt", "leftDaysToDelete", "contactProfileDownloadBaseUrl", "isPlus", "isSubscribe", "fullHashedAccountId", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(IZZZLjava/lang/String;JLjava/lang/Integer;Ljava/lang/String;ZZLjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "k", "(Lcom/kakao/talk/drawer/model/UserInfoResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "getActivated$annotations", "()V", "b", "h", "getSuspended$annotations", "c", "e", "getHold$annotations", "d", "Ljava/lang/String;", "getDownloadBaseUrl$annotations", "J", "g", "()J", "getSubscriptionStatusUpdatedAt$annotations", "f", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "getLeftDaysToDelete$annotations", "getContactProfileDownloadBaseUrl$annotations", "i", "isPlus$annotations", "j", "isSubscribe$annotations", "getFullHashedAccountId$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserInfoResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean activated;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean suspended;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean hold;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String downloadBaseUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long subscriptionStatusUpdatedAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Integer leftDaysToDelete;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String contactProfileDownloadBaseUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean plus;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean subscribe;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String fullHashedAccountId;

    /* JADX INFO: compiled from: UserInfoResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/UserInfoResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/UserInfoResponse;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UserInfoResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: UserInfoResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/model/UserInfoResponse.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/model/UserInfoResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/model/UserInfoResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/model/UserInfoResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<UserInfoResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.model.UserInfoResponse", aVar, 10);
            j0.p("activated", false);
            j0.p("suspended", false);
            j0.p("hold", false);
            j0.p("downloadBaseUrl", true);
            j0.p("subscriptionStatusUpdatedAt", true);
            j0.p("leftDaysToDelete", true);
            j0.p("contactProfileDownloadBaseUrl", true);
            j0.p("plus", false);
            j0.p("subscribe", false);
            j0.p("fullHashedAccountId", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final UserInfoResponse deserialize(Decoder decoder) throws UnknownFieldException {
            boolean zC;
            String str;
            String str2;
            Integer num;
            String str3;
            boolean z;
            boolean z2;
            int i;
            boolean z3;
            boolean z4;
            long j;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.c cVarB = decoder.b(serialDescriptor);
            int i2 = 9;
            int i3 = 7;
            if (cVarB.i()) {
                zC = cVarB.C(serialDescriptor, 0);
                boolean zC2 = cVarB.C(serialDescriptor, 1);
                boolean zC3 = cVarB.C(serialDescriptor, 2);
                Y0 y0 = Y0.a;
                String str4 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                long jD = cVarB.d(serialDescriptor, 4);
                Integer num2 = (Integer) cVarB.y(serialDescriptor, 5, X.a, (Object) null);
                String str5 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                boolean zC4 = cVarB.C(serialDescriptor, 7);
                boolean zC5 = cVarB.C(serialDescriptor, 8);
                str = (String) cVarB.y(serialDescriptor, 9, y0, (Object) null);
                z = zC4;
                str2 = str5;
                num = num2;
                str3 = str4;
                z2 = zC5;
                i = 1023;
                z3 = zC3;
                z4 = zC2;
                j = jD;
            } else {
                boolean z5 = true;
                zC = false;
                boolean zC6 = false;
                boolean zC7 = false;
                String str6 = null;
                String str7 = null;
                Integer num3 = null;
                long jD2 = 0;
                boolean zC8 = false;
                boolean zC9 = false;
                int i4 = 0;
                String str8 = null;
                while (z5) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z5 = false;
                            i3 = 7;
                            break;
                        case 0:
                            i4 |= 1;
                            zC = cVarB.C(serialDescriptor, 0);
                            i2 = 9;
                            i3 = 7;
                            break;
                        case 1:
                            zC7 = cVarB.C(serialDescriptor, 1);
                            i4 |= 2;
                            i2 = 9;
                            i3 = 7;
                            break;
                        case 2:
                            zC6 = cVarB.C(serialDescriptor, 2);
                            i4 |= 4;
                            i2 = 9;
                            i3 = 7;
                            break;
                        case 3:
                            str8 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str8);
                            i4 |= 8;
                            i2 = 9;
                            i3 = 7;
                            break;
                        case 4:
                            jD2 = cVarB.d(serialDescriptor, 4);
                            i4 |= 16;
                            break;
                        case 5:
                            num3 = (Integer) cVarB.y(serialDescriptor, 5, X.a, num3);
                            i4 |= 32;
                            break;
                        case 6:
                            str7 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str7);
                            i4 |= 64;
                            break;
                        case 7:
                            zC8 = cVarB.C(serialDescriptor, i3);
                            i4 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        case 8:
                            zC9 = cVarB.C(serialDescriptor, 8);
                            i4 |= 256;
                            break;
                        case 9:
                            str6 = (String) cVarB.y(serialDescriptor, i2, Y0.a, str6);
                            i4 |= 512;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                str = str6;
                str2 = str7;
                num = num3;
                str3 = str8;
                z = zC8;
                z2 = zC9;
                i = i4;
                z3 = zC6;
                z4 = zC7;
                j = jD2;
            }
            boolean z6 = zC;
            cVarB.c(serialDescriptor);
            return new UserInfoResponse(i, z6, z4, z3, str3, j, num, str2, z, z2, str, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, UserInfoResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            UserInfoResponse.k(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(y0);
            KSerializer<?> kSerializerU2 = Ny0.a.u(X.a);
            KSerializer<?> kSerializerU3 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU4 = Ny0.a.u(y0);
            i iVar = i.a;
            return new KSerializer[]{iVar, iVar, iVar, kSerializerU, i0.a, kSerializerU2, kSerializerU3, iVar, iVar, kSerializerU4};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ UserInfoResponse(int i, boolean z, boolean z2, boolean z3, String str, long j, Integer num, String str2, boolean z4, boolean z5, String str3, T0 t0) {
        if (391 != (i & 391)) {
            E0.b(i, 391, a.a.getDescriptor());
        }
        this.activated = z;
        this.suspended = z2;
        this.hold = z3;
        if ((i & 8) == 0) {
            this.downloadBaseUrl = null;
        } else {
            this.downloadBaseUrl = str;
        }
        if ((i & 16) == 0) {
            this.subscriptionStatusUpdatedAt = 0L;
        } else {
            this.subscriptionStatusUpdatedAt = j;
        }
        if ((i & 32) == 0) {
            this.leftDaysToDelete = null;
        } else {
            this.leftDaysToDelete = num;
        }
        if ((i & 64) == 0) {
            this.contactProfileDownloadBaseUrl = null;
        } else {
            this.contactProfileDownloadBaseUrl = str2;
        }
        this.plus = z4;
        this.subscribe = z5;
        if ((i & 512) == 0) {
            this.fullHashedAccountId = null;
        } else {
            this.fullHashedAccountId = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void k(UserInfoResponse self, d output, SerialDescriptor serialDesc) {
        output.m(serialDesc, 0, self.activated);
        output.m(serialDesc, 1, self.suspended);
        output.m(serialDesc, 2, self.hold);
        if (output.o(serialDesc, 3) || self.downloadBaseUrl != null) {
            output.z(serialDesc, 3, Y0.a, self.downloadBaseUrl);
        }
        if (output.o(serialDesc, 4) || self.subscriptionStatusUpdatedAt != 0) {
            output.s(serialDesc, 4, self.subscriptionStatusUpdatedAt);
        }
        if (output.o(serialDesc, 5) || self.leftDaysToDelete != null) {
            output.z(serialDesc, 5, X.a, self.leftDaysToDelete);
        }
        if (output.o(serialDesc, 6) || self.contactProfileDownloadBaseUrl != null) {
            output.z(serialDesc, 6, Y0.a, self.contactProfileDownloadBaseUrl);
        }
        output.m(serialDesc, 7, self.plus);
        output.m(serialDesc, 8, self.subscribe);
        if (!output.o(serialDesc, 9) && self.fullHashedAccountId == null) {
            return;
        }
        output.z(serialDesc, 9, Y0.a, self.fullHashedAccountId);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getActivated() {
        return this.activated;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContactProfileDownloadBaseUrl() {
        return this.contactProfileDownloadBaseUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDownloadBaseUrl() {
        return this.downloadBaseUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getFullHashedAccountId() {
        return this.fullHashedAccountId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getHold() {
        return this.hold;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfoResponse)) {
            return false;
        }
        UserInfoResponse userInfoResponse = (UserInfoResponse) other;
        return this.activated == userInfoResponse.activated && this.suspended == userInfoResponse.suspended && this.hold == userInfoResponse.hold && Intrinsics.e(this.downloadBaseUrl, userInfoResponse.downloadBaseUrl) && this.subscriptionStatusUpdatedAt == userInfoResponse.subscriptionStatusUpdatedAt && Intrinsics.e(this.leftDaysToDelete, userInfoResponse.leftDaysToDelete) && Intrinsics.e(this.contactProfileDownloadBaseUrl, userInfoResponse.contactProfileDownloadBaseUrl) && this.plus == userInfoResponse.plus && this.subscribe == userInfoResponse.subscribe && Intrinsics.e(this.fullHashedAccountId, userInfoResponse.fullHashedAccountId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getLeftDaysToDelete() {
        return this.leftDaysToDelete;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getSubscriptionStatusUpdatedAt() {
        return this.subscriptionStatusUpdatedAt;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getSuspended() {
        return this.suspended;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.activated) * 31) + Boolean.hashCode(this.suspended)) * 31) + Boolean.hashCode(this.hold)) * 31;
        String str = this.downloadBaseUrl;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.subscriptionStatusUpdatedAt)) * 31;
        Integer num = this.leftDaysToDelete;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.contactProfileDownloadBaseUrl;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.plus)) * 31) + Boolean.hashCode(this.subscribe)) * 31;
        String str3 = this.fullHashedAccountId;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getPlus() {
        return this.plus;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getSubscribe() {
        return this.subscribe;
    }

    public String toString() {
        return "UserInfoResponse(activated=" + this.activated + ", suspended=" + this.suspended + ", hold=" + this.hold + ", downloadBaseUrl='" + this.downloadBaseUrl + "', subscriptionStatusUpdatedAt=" + this.subscriptionStatusUpdatedAt + ", plus=" + this.plus + ", subscribe=" + this.subscribe + ", fullHashedAccountId=" + this.fullHashedAccountId + ")";
    }
}
