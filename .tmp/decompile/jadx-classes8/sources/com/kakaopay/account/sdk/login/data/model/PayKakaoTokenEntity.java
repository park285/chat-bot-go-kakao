package com.kakaopay.account.sdk.login.data.model;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import android.os.Parcel;
import android.os.Parcelable;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: PayKakaoTokenEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b'\b\u0087\b\u0018\u0000 Q2\u00020\u0001:\u0002RQB_\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fBk\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u001eJ\u001d\u0010#\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0010¢\u0006\u0004\b%\u0010&Jh\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b+\u0010&J\u001a\u0010.\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010*\"\u0004\b3\u00104R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00101\u001a\u0004\b6\u0010*\"\u0004\b7\u00104R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00101\u001a\u0004\b9\u0010*\"\u0004\b:\u00104R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010<\u001a\u0004\bB\u0010>\"\u0004\bC\u0010@R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u00101\u001a\u0004\bE\u0010*\"\u0004\bF\u00104R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010M\u001a\u0004\bN\u0010\u001e\"\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "Landroid/os/Parcelable;", "", "grantType", "accessToken", "refreshToken", "", "refreshTokenExpiresAt", "expiresAt", "thirdParty", "", "agreedKakaoTermsList", "", "exposedTerms", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/util/List;Z)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/util/List;ZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "q", "(Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "l", "()Z", "m", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/util/List;Z)Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "C", "Ljava/lang/String;", "getGrantType", "setGrantType", "(Ljava/lang/String;)V", "D", "h", "setAccessToken", "E", "j", "setRefreshToken", "F", "J", "k", "()J", "setRefreshTokenExpiresAt", "(J)V", "G", "i", "setExpiresAt", "H", "getThirdParty", "setThirdParty", "I", "Ljava/util/List;", "getAgreedKakaoTermsList", "()Ljava/util/List;", "setAgreedKakaoTermsList", "(Ljava/util/List;)V", "Z", "getExposedTerms", "setExposedTerms", "(Z)V", "Companion", "a", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayKakaoTokenEntity implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public String grantType;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public String accessToken;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public String refreshToken;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public long refreshTokenExpiresAt;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public long expiresAt;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public String thirdParty;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public List<String> agreedKakaoTermsList;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public boolean exposedTerms;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int K = 8;
    public static final Parcelable.Creator<PayKakaoTokenEntity> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] L = {null, null, null, null, null, null, new f<>(Y0.a), null};

    /* JADX INFO: compiled from: PayKakaoTokenEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PayKakaoTokenEntity> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PayKakaoTokenEntity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<PayKakaoTokenEntity> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PayKakaoTokenEntity createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new PayKakaoTokenEntity(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.createStringArrayList(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PayKakaoTokenEntity[] newArray(int i) {
            return new PayKakaoTokenEntity[i];
        }
    }

    public PayKakaoTokenEntity() {
        this((String) null, (String) null, (String) null, 0L, 0L, (String) null, (List) null, false, 255, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayKakaoTokenEntity c(PayKakaoTokenEntity payKakaoTokenEntity, String str, String str2, String str3, long j, long j2, String str4, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payKakaoTokenEntity.grantType;
        }
        if ((i & 2) != 0) {
            str2 = payKakaoTokenEntity.accessToken;
        }
        if ((i & 4) != 0) {
            str3 = payKakaoTokenEntity.refreshToken;
        }
        if ((i & 8) != 0) {
            j = payKakaoTokenEntity.refreshTokenExpiresAt;
        }
        if ((i & 16) != 0) {
            j2 = payKakaoTokenEntity.expiresAt;
        }
        if ((i & 32) != 0) {
            str4 = payKakaoTokenEntity.thirdParty;
        }
        if ((i & 64) != 0) {
            list = payKakaoTokenEntity.agreedKakaoTermsList;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0) {
            z = payKakaoTokenEntity.exposedTerms;
        }
        boolean z2 = z;
        String str5 = str4;
        long j3 = j2;
        long j4 = j;
        String str6 = str3;
        return payKakaoTokenEntity.b(str, str2, str6, j4, j3, str5, list, z2);
    }

    @JvmStatic
    public static final /* synthetic */ void q(PayKakaoTokenEntity self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = L;
        if (output.o(serialDesc, 0) || !Intrinsics.e(self.grantType, "access_token")) {
            output.n(serialDesc, 0, self.grantType);
        }
        if (output.o(serialDesc, 1) || !Intrinsics.e(self.accessToken, "")) {
            output.n(serialDesc, 1, self.accessToken);
        }
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.refreshToken, "")) {
            output.n(serialDesc, 2, self.refreshToken);
        }
        if (output.o(serialDesc, 3) || self.refreshTokenExpiresAt != 0) {
            output.s(serialDesc, 3, self.refreshTokenExpiresAt);
        }
        if (output.o(serialDesc, 4) || self.expiresAt != 0) {
            output.s(serialDesc, 4, self.expiresAt);
        }
        if (output.o(serialDesc, 5) || !Intrinsics.e(self.thirdParty, "")) {
            output.n(serialDesc, 5, self.thirdParty);
        }
        if (output.o(serialDesc, 6) || self.agreedKakaoTermsList != null) {
            output.z(serialDesc, 6, pVarArr[6], self.agreedKakaoTermsList);
        }
        if (output.o(serialDesc, 7) || self.exposedTerms) {
            output.m(serialDesc, 7, self.exposedTerms);
        }
    }

    public final PayKakaoTokenEntity b(String grantType, String accessToken, String refreshToken, long refreshTokenExpiresAt, long expiresAt, String thirdParty, List<String> agreedKakaoTermsList, boolean exposedTerms) {
        Intrinsics.j(grantType, "grantType");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(refreshToken, "refreshToken");
        Intrinsics.j(thirdParty, "thirdParty");
        return new PayKakaoTokenEntity(grantType, accessToken, refreshToken, refreshTokenExpiresAt, expiresAt, thirdParty, agreedKakaoTermsList, exposedTerms);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayKakaoTokenEntity)) {
            return false;
        }
        PayKakaoTokenEntity payKakaoTokenEntity = (PayKakaoTokenEntity) other;
        return Intrinsics.e(this.grantType, payKakaoTokenEntity.grantType) && Intrinsics.e(this.accessToken, payKakaoTokenEntity.accessToken) && Intrinsics.e(this.refreshToken, payKakaoTokenEntity.refreshToken) && this.refreshTokenExpiresAt == payKakaoTokenEntity.refreshTokenExpiresAt && this.expiresAt == payKakaoTokenEntity.expiresAt && Intrinsics.e(this.thirdParty, payKakaoTokenEntity.thirdParty) && Intrinsics.e(this.agreedKakaoTermsList, payKakaoTokenEntity.agreedKakaoTermsList) && this.exposedTerms == payKakaoTokenEntity.exposedTerms;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.grantType.hashCode() * 31) + this.accessToken.hashCode()) * 31) + this.refreshToken.hashCode()) * 31) + Long.hashCode(this.refreshTokenExpiresAt)) * 31) + Long.hashCode(this.expiresAt)) * 31) + this.thirdParty.hashCode()) * 31;
        List<String> list = this.agreedKakaoTermsList;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.exposedTerms);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getExpiresAt() {
        return this.expiresAt;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getRefreshTokenExpiresAt() {
        return this.refreshTokenExpiresAt;
    }

    public final boolean l() {
        return StringsKt__StringsKt.z0(this.accessToken) || this.expiresAt <= System.currentTimeMillis();
    }

    public final boolean m() {
        return StringsKt__StringsKt.z0(this.refreshToken) || this.refreshTokenExpiresAt <= System.currentTimeMillis();
    }

    public String toString() {
        return "PayKakaoTokenEntity(grantType=" + this.grantType + ", accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", refreshTokenExpiresAt=" + this.refreshTokenExpiresAt + ", expiresAt=" + this.expiresAt + ", thirdParty=" + this.thirdParty + ", agreedKakaoTermsList=" + this.agreedKakaoTermsList + ", exposedTerms=" + this.exposedTerms + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.grantType);
        dest.writeString(this.accessToken);
        dest.writeString(this.refreshToken);
        dest.writeLong(this.refreshTokenExpiresAt);
        dest.writeLong(this.expiresAt);
        dest.writeString(this.thirdParty);
        dest.writeStringList(this.agreedKakaoTermsList);
        dest.writeInt(this.exposedTerms ? 1 : 0);
    }

    public /* synthetic */ PayKakaoTokenEntity(int i, String str, String str2, String str3, long j, long j2, String str4, List list, boolean z, T0 t0) {
        this.grantType = (i & 1) == 0 ? "access_token" : str;
        if ((i & 2) == 0) {
            this.accessToken = "";
        } else {
            this.accessToken = str2;
        }
        if ((i & 4) == 0) {
            this.refreshToken = "";
        } else {
            this.refreshToken = str3;
        }
        if ((i & 8) == 0) {
            this.refreshTokenExpiresAt = 0L;
        } else {
            this.refreshTokenExpiresAt = j;
        }
        if ((i & 16) == 0) {
            this.expiresAt = 0L;
        } else {
            this.expiresAt = j2;
        }
        if ((i & 32) == 0) {
            this.thirdParty = "";
        } else {
            this.thirdParty = str4;
        }
        if ((i & 64) == 0) {
            this.agreedKakaoTermsList = null;
        } else {
            this.agreedKakaoTermsList = list;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.exposedTerms = false;
        } else {
            this.exposedTerms = z;
        }
    }

    public PayKakaoTokenEntity(String str, String str2, String str3, long j, long j2, String str4, List<String> list, boolean z) {
        Intrinsics.j(str, "grantType");
        Intrinsics.j(str2, "accessToken");
        Intrinsics.j(str3, "refreshToken");
        Intrinsics.j(str4, "thirdParty");
        this.grantType = str;
        this.accessToken = str2;
        this.refreshToken = str3;
        this.refreshTokenExpiresAt = j;
        this.expiresAt = j2;
        this.thirdParty = str4;
        this.agreedKakaoTermsList = list;
        this.exposedTerms = z;
    }

    public /* synthetic */ PayKakaoTokenEntity(String str, String str2, String str3, long j, long j2, String str4, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "access_token" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? 0L : j2, (i & 32) != 0 ? "" : str4, (i & 64) != 0 ? null : list, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? false : z);
    }
}
