package com.kakaopay.account.sdk.client.kakao;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayKakaoOAuthClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;", "Landroid/os/Parcelable;", "KakaoTalk", "KakaoAccount", "RestApi", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType$KakaoAccount;", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType$KakaoTalk;", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType$RestApi;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PayKakaoLoginType extends Parcelable {

    /* JADX INFO: compiled from: PayKakaoOAuthClient.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType$KakaoAccount;", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;", "", "requireNewLogin", "", "scopes", "<init>", "(ZLjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "C", "Z", "a", "()Z", "D", "Ljava/lang/String;", "b", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class KakaoAccount implements PayKakaoLoginType {
        public static final Parcelable.Creator<KakaoAccount> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
        public final boolean requireNewLogin;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
        public final String scopes;

        /* JADX INFO: compiled from: PayKakaoOAuthClient.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<KakaoAccount> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final KakaoAccount createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new KakaoAccount(parcel.readInt() != 0, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KakaoAccount[] newArray(int i) {
                return new KakaoAccount[i];
            }
        }

        public KakaoAccount(boolean z, String str) {
            this.requireNewLogin = z;
            this.scopes = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getRequireNewLogin() {
            return this.requireNewLogin;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getScopes() {
            return this.scopes;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KakaoAccount)) {
                return false;
            }
            KakaoAccount kakaoAccount = (KakaoAccount) other;
            return this.requireNewLogin == kakaoAccount.requireNewLogin && Intrinsics.e(this.scopes, kakaoAccount.scopes);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.requireNewLogin) * 31;
            String str = this.scopes;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "KakaoAccount(requireNewLogin=" + this.requireNewLogin + ", scopes=" + this.scopes + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeInt(this.requireNewLogin ? 1 : 0);
            dest.writeString(this.scopes);
        }

        public /* synthetic */ KakaoAccount(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: PayKakaoOAuthClient.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType$KakaoTalk;", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;", "<init>", "()V", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class KakaoTalk implements PayKakaoLoginType {
        public static final KakaoTalk C = new KakaoTalk();
        public static final Parcelable.Creator<KakaoTalk> CREATOR = new a();

        /* JADX INFO: compiled from: PayKakaoOAuthClient.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<KakaoTalk> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final KakaoTalk createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                parcel.readInt();
                return KakaoTalk.C;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KakaoTalk[] newArray(int i) {
                return new KakaoTalk[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof KakaoTalk);
        }

        public int hashCode() {
            return -917742644;
        }

        public String toString() {
            return "KakaoTalk";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: PayKakaoOAuthClient.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012¨\u0006 "}, d2 = {"Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType$RestApi;", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoAuthorizeType;", "authorizeType", "", "scope", "<init>", "(Lcom/kakaopay/account/sdk/client/kakao/PayKakaoAuthorizeType;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "C", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoAuthorizeType;", "a", "()Lcom/kakaopay/account/sdk/client/kakao/PayKakaoAuthorizeType;", "D", "Ljava/lang/String;", "b", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RestApi implements PayKakaoLoginType {
        public static final Parcelable.Creator<RestApi> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
        public final PayKakaoAuthorizeType authorizeType;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
        public final String scope;

        /* JADX INFO: compiled from: PayKakaoOAuthClient.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<RestApi> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RestApi createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new RestApi((PayKakaoAuthorizeType) parcel.readParcelable(RestApi.class.getClassLoader()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RestApi[] newArray(int i) {
                return new RestApi[i];
            }
        }

        public RestApi(PayKakaoAuthorizeType payKakaoAuthorizeType, String str) {
            Intrinsics.j(payKakaoAuthorizeType, "authorizeType");
            this.authorizeType = payKakaoAuthorizeType;
            this.scope = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PayKakaoAuthorizeType getAuthorizeType() {
            return this.authorizeType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getScope() {
            return this.scope;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RestApi)) {
                return false;
            }
            RestApi restApi = (RestApi) other;
            return Intrinsics.e(this.authorizeType, restApi.authorizeType) && Intrinsics.e(this.scope, restApi.scope);
        }

        public int hashCode() {
            int iHashCode = this.authorizeType.hashCode() * 31;
            String str = this.scope;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "RestApi(authorizeType=" + this.authorizeType + ", scope=" + this.scope + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeParcelable(this.authorizeType, flags);
            dest.writeString(this.scope);
        }
    }
}
