package com.kakaopay.account.sdk.login.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayKakaoTokenAuthEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u0015¨\u0006'"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "code", "state", "error", "errorDescription", "scope", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "C", "Ljava/lang/String;", "c", "D", "getState", "E", "h", "F", "i", "G", "j", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayKakaoTokenAuthEntity implements Parcelable, Serializable {
    public static final Parcelable.Creator<PayKakaoTokenAuthEntity> CREATOR = new a();

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final String code;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final String state;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final String error;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final String errorDescription;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final String scope;

    /* JADX INFO: compiled from: PayKakaoTokenAuthEntity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<PayKakaoTokenAuthEntity> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PayKakaoTokenAuthEntity createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new PayKakaoTokenAuthEntity(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PayKakaoTokenAuthEntity[] newArray(int i) {
            return new PayKakaoTokenAuthEntity[i];
        }
    }

    public PayKakaoTokenAuthEntity() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayKakaoTokenAuthEntity)) {
            return false;
        }
        PayKakaoTokenAuthEntity payKakaoTokenAuthEntity = (PayKakaoTokenAuthEntity) other;
        return Intrinsics.e(this.code, payKakaoTokenAuthEntity.code) && Intrinsics.e(this.state, payKakaoTokenAuthEntity.state) && Intrinsics.e(this.error, payKakaoTokenAuthEntity.error) && Intrinsics.e(this.errorDescription, payKakaoTokenAuthEntity.errorDescription) && Intrinsics.e(this.scope, payKakaoTokenAuthEntity.scope);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public int hashCode() {
        int iHashCode = ((((((this.code.hashCode() * 31) + this.state.hashCode()) * 31) + this.error.hashCode()) * 31) + this.errorDescription.hashCode()) * 31;
        String str = this.scope;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    public String toString() {
        return "PayKakaoTokenAuthEntity(code=" + this.code + ", state=" + this.state + ", error=" + this.error + ", errorDescription=" + this.errorDescription + ", scope=" + this.scope + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.code);
        dest.writeString(this.state);
        dest.writeString(this.error);
        dest.writeString(this.errorDescription);
        dest.writeString(this.scope);
    }

    public PayKakaoTokenAuthEntity(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.j(str, "code");
        Intrinsics.j(str2, "state");
        Intrinsics.j(str3, "error");
        Intrinsics.j(str4, "errorDescription");
        this.code = str;
        this.state = str2;
        this.error = str3;
        this.errorDescription = str4;
        this.scope = str5;
    }

    public /* synthetic */ PayKakaoTokenAuthEntity(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? null : str5);
    }
}
