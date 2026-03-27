package com.kakaopay.account.sdk.client.pay;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayOauthClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;", "Landroid/os/Parcelable;", "name", "", "getName", "()Ljava/lang/String;", "Auth", "KakaoTalk", "KakaoAccount", "RestAPI", "Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType$Auth;", "Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType$KakaoAccount;", "Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType$KakaoTalk;", "Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType$RestAPI;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PayOAuthLoginType extends Parcelable {

    /* JADX INFO: compiled from: PayOauthClient.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType$Auth;", "Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Auth implements PayOAuthLoginType {
        public static final Auth C = new Auth();
        public static final Parcelable.Creator<Auth> CREATOR = new a();

        /* JADX INFO: compiled from: PayOauthClient.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<Auth> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Auth createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                parcel.readInt();
                return Auth.C;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Auth[] newArray(int i) {
                return new Auth[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.kakaopay.account.sdk.client.pay.PayOAuthLoginType
        public String getName() {
            return "AUTH";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: PayOauthClient.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000eJ\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType$KakaoAccount;", "Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;", "", "requireNewLogin", "<init>", "(Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "C", "Z", "a", "()Z", "getName", "name", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class KakaoAccount implements PayOAuthLoginType {
        public static final Parcelable.Creator<KakaoAccount> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
        public final boolean requireNewLogin;

        /* JADX INFO: compiled from: PayOauthClient.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<KakaoAccount> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final KakaoAccount createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new KakaoAccount(parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KakaoAccount[] newArray(int i) {
                return new KakaoAccount[i];
            }
        }

        public KakaoAccount(boolean z) {
            this.requireNewLogin = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getRequireNewLogin() {
            return this.requireNewLogin;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof KakaoAccount) && this.requireNewLogin == ((KakaoAccount) other).requireNewLogin;
        }

        @Override // com.kakaopay.account.sdk.client.pay.PayOAuthLoginType
        public String getName() {
            return "KAKAO_ACCOUNT";
        }

        public int hashCode() {
            return Boolean.hashCode(this.requireNewLogin);
        }

        public String toString() {
            return "KakaoAccount(requireNewLogin=" + this.requireNewLogin + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeInt(this.requireNewLogin ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: PayOauthClient.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType$KakaoTalk;", "Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class KakaoTalk implements PayOAuthLoginType {
        public static final KakaoTalk C = new KakaoTalk();
        public static final Parcelable.Creator<KakaoTalk> CREATOR = new a();

        /* JADX INFO: compiled from: PayOauthClient.kt */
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

        @Override // com.kakaopay.account.sdk.client.pay.PayOAuthLoginType
        public String getName() {
            return "KAKAO_TALK";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: PayOauthClient.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType$RestAPI;", "Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;", "", "xAuthVersion", "<init>", "(Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "C", "Ljava/lang/String;", "a", "getName", "name", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RestAPI implements PayOAuthLoginType {
        public static final Parcelable.Creator<RestAPI> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
        public final String xAuthVersion;

        /* JADX INFO: compiled from: PayOauthClient.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<RestAPI> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RestAPI createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new RestAPI(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RestAPI[] newArray(int i) {
                return new RestAPI[i];
            }
        }

        public RestAPI(String str) {
            Intrinsics.j(str, "xAuthVersion");
            this.xAuthVersion = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getXAuthVersion() {
            return this.xAuthVersion;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RestAPI) && Intrinsics.e(this.xAuthVersion, ((RestAPI) other).xAuthVersion);
        }

        @Override // com.kakaopay.account.sdk.client.pay.PayOAuthLoginType
        public String getName() {
            return "KAKAO_REST_API";
        }

        public int hashCode() {
            return this.xAuthVersion.hashCode();
        }

        public String toString() {
            return "RestAPI(xAuthVersion=" + this.xAuthVersion + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeString(this.xAuthVersion);
        }
    }

    String getName();
}
