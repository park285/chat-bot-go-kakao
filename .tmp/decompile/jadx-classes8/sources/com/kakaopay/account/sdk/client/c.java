package com.kakaopay.account.sdk.client;

import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\r\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u0082\u0001\r\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/kakaopay/account/sdk/client/c;", "", "h", "f", "i", "b", "l", "m", "k", "a", "e", "d", "j", "g", "c", "Lcom/kakaopay/account/sdk/client/c$a;", "Lcom/kakaopay/account/sdk/client/c$b;", "Lcom/kakaopay/account/sdk/client/c$c;", "Lcom/kakaopay/account/sdk/client/c$d;", "Lcom/kakaopay/account/sdk/client/c$e;", "Lcom/kakaopay/account/sdk/client/c$f;", "Lcom/kakaopay/account/sdk/client/c$g;", "Lcom/kakaopay/account/sdk/client/c$h;", "Lcom/kakaopay/account/sdk/client/c$i;", "Lcom/kakaopay/account/sdk/client/c$j;", "Lcom/kakaopay/account/sdk/client/c$k;", "Lcom/kakaopay/account/sdk/client/c$l;", "Lcom/kakaopay/account/sdk/client/c$m;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c {

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.c$a, reason: from toString */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$a;", "Lcom/kakaopay/account/sdk/client/c;", "", "tokenTransactionId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AccountSwitching implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String tokenTransactionId;

        public AccountSwitching(String str) {
            Intrinsics.j(str, "tokenTransactionId");
            this.tokenTransactionId = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getTokenTransactionId() {
            return this.tokenTransactionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AccountSwitching) && Intrinsics.e(this.tokenTransactionId, ((AccountSwitching) other).tokenTransactionId);
        }

        public int hashCode() {
            return this.tokenTransactionId.hashCode();
        }

        public String toString() {
            return "AccountSwitching(tokenTransactionId=" + this.tokenTransactionId + ")";
        }
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.c$b, reason: from toString */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$b;", "Lcom/kakaopay/account/sdk/client/c;", "", "tokenTransactionId", "authTransactionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Auth implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String tokenTransactionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String authTransactionId;

        public Auth(String str, String str2) {
            Intrinsics.j(str, "tokenTransactionId");
            Intrinsics.j(str2, "authTransactionId");
            this.tokenTransactionId = str;
            this.authTransactionId = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAuthTransactionId() {
            return this.authTransactionId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTokenTransactionId() {
            return this.tokenTransactionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Auth)) {
                return false;
            }
            Auth auth = (Auth) other;
            return Intrinsics.e(this.tokenTransactionId, auth.tokenTransactionId) && Intrinsics.e(this.authTransactionId, auth.authTransactionId);
        }

        public int hashCode() {
            return (this.tokenTransactionId.hashCode() * 31) + this.authTransactionId.hashCode();
        }

        public String toString() {
            return "Auth(tokenTransactionId=" + this.tokenTransactionId + ", authTransactionId=" + this.authTransactionId + ")";
        }
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.c$c, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$c;", "Lcom/kakaopay/account/sdk/client/c;", "", "code", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AuthorizeCodeCompleted implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String code;

        public AuthorizeCodeCompleted(String str) {
            Intrinsics.j(str, "code");
            this.code = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AuthorizeCodeCompleted) && Intrinsics.e(this.code, ((AuthorizeCodeCompleted) other).code);
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return "AuthorizeCodeCompleted(code=" + this.code + ")";
        }
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.c$d, reason: from toString */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$d;", "Lcom/kakaopay/account/sdk/client/c;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cancel implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Throwable throwable;

        public Cancel(Throwable th) {
            Intrinsics.j(th, "throwable");
            this.throwable = th;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Cancel) && Intrinsics.e(this.throwable, ((Cancel) other).throwable);
        }

        public int hashCode() {
            return this.throwable.hashCode();
        }

        public String toString() {
            return "Cancel(throwable=" + this.throwable + ")";
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$e;", "Lcom/kakaopay/account/sdk/client/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class e implements c {
        public static final e a = new e();

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return 452941969;
        }

        public String toString() {
            return "FinishSameCiWithExistIdLogin";
        }
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.c$f, reason: from toString */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$f;", "Lcom/kakaopay/account/sdk/client/c;", "", "scopes", "", "requireNewLogin", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Z", "()Z", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class KakaoAccountLogin implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String scopes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean requireNewLogin;

        public KakaoAccountLogin(String str, boolean z) {
            this.scopes = str;
            this.requireNewLogin = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getRequireNewLogin() {
            return this.requireNewLogin;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getScopes() {
            return this.scopes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KakaoAccountLogin)) {
                return false;
            }
            KakaoAccountLogin kakaoAccountLogin = (KakaoAccountLogin) other;
            return Intrinsics.e(this.scopes, kakaoAccountLogin.scopes) && this.requireNewLogin == kakaoAccountLogin.requireNewLogin;
        }

        public int hashCode() {
            String str = this.scopes;
            return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.requireNewLogin);
        }

        public String toString() {
            return "KakaoAccountLogin(scopes=" + this.scopes + ", requireNewLogin=" + this.requireNewLogin + ")";
        }
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.c$g, reason: from toString */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$g;", "Lcom/kakaopay/account/sdk/client/c;", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "token", "<init>", "(Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "()Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class KakaoLoginCompleted implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final PayKakaoTokenEntity token;

        public KakaoLoginCompleted(PayKakaoTokenEntity payKakaoTokenEntity) {
            Intrinsics.j(payKakaoTokenEntity, "token");
            this.token = payKakaoTokenEntity;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PayKakaoTokenEntity getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof KakaoLoginCompleted) && Intrinsics.e(this.token, ((KakaoLoginCompleted) other).token);
        }

        public int hashCode() {
            return this.token.hashCode();
        }

        public String toString() {
            return "KakaoLoginCompleted(token=" + this.token + ")";
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$h;", "Lcom/kakaopay/account/sdk/client/c;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements c {
        public static final h a = new h();
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.c$i, reason: from toString */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$i;", "Lcom/kakaopay/account/sdk/client/c;", "", "prompt", "scopes", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPrompt", "b", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class KakaoTerms implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String prompt;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String scopes;

        public KakaoTerms(String str, String str2) {
            this.prompt = str;
            this.scopes = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getScopes() {
            return this.scopes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KakaoTerms)) {
                return false;
            }
            KakaoTerms kakaoTerms = (KakaoTerms) other;
            return Intrinsics.e(this.prompt, kakaoTerms.prompt) && Intrinsics.e(this.scopes, kakaoTerms.scopes);
        }

        public int hashCode() {
            String str = this.prompt;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.scopes;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "KakaoTerms(prompt=" + this.prompt + ", scopes=" + this.scopes + ")";
        }
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.c$j, reason: from toString */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$j;", "Lcom/kakaopay/account/sdk/client/c;", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "token", "<init>", "(Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "()Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PayLoginCompleted implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final PayIndependenceTokenEntity token;

        public PayLoginCompleted(PayIndependenceTokenEntity payIndependenceTokenEntity) {
            Intrinsics.j(payIndependenceTokenEntity, "token");
            this.token = payIndependenceTokenEntity;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PayIndependenceTokenEntity getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PayLoginCompleted) && Intrinsics.e(this.token, ((PayLoginCompleted) other).token);
        }

        public int hashCode() {
            return this.token.hashCode();
        }

        public String toString() {
            return "PayLoginCompleted(token=" + this.token + ")";
        }
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.c$k, reason: from toString */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$k;", "Lcom/kakaopay/account/sdk/client/c;", "", "tokenTransactionId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SameCi implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String tokenTransactionId;

        public SameCi(String str) {
            Intrinsics.j(str, "tokenTransactionId");
            this.tokenTransactionId = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getTokenTransactionId() {
            return this.tokenTransactionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SameCi) && Intrinsics.e(this.tokenTransactionId, ((SameCi) other).tokenTransactionId);
        }

        public int hashCode() {
            return this.tokenTransactionId.hashCode();
        }

        public String toString() {
            return "SameCi(tokenTransactionId=" + this.tokenTransactionId + ")";
        }
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.c$l, reason: from toString */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$l;", "Lcom/kakaopay/account/sdk/client/c;", "", "tokenTransactionId", "policyTransactionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SignIn implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String tokenTransactionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String policyTransactionId;

        public SignIn(String str, String str2) {
            Intrinsics.j(str, "tokenTransactionId");
            Intrinsics.j(str2, "policyTransactionId");
            this.tokenTransactionId = str;
            this.policyTransactionId = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPolicyTransactionId() {
            return this.policyTransactionId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTokenTransactionId() {
            return this.tokenTransactionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignIn)) {
                return false;
            }
            SignIn signIn = (SignIn) other;
            return Intrinsics.e(this.tokenTransactionId, signIn.tokenTransactionId) && Intrinsics.e(this.policyTransactionId, signIn.policyTransactionId);
        }

        public int hashCode() {
            return (this.tokenTransactionId.hashCode() * 31) + this.policyTransactionId.hashCode();
        }

        public String toString() {
            return "SignIn(tokenTransactionId=" + this.tokenTransactionId + ", policyTransactionId=" + this.policyTransactionId + ")";
        }
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.c$m, reason: from toString */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/kakaopay/account/sdk/client/c$m;", "Lcom/kakaopay/account/sdk/client/c;", "", "tokenTransactionId", "policyTransactionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SignUp implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String tokenTransactionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String policyTransactionId;

        public SignUp(String str, String str2) {
            Intrinsics.j(str, "tokenTransactionId");
            Intrinsics.j(str2, "policyTransactionId");
            this.tokenTransactionId = str;
            this.policyTransactionId = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPolicyTransactionId() {
            return this.policyTransactionId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTokenTransactionId() {
            return this.tokenTransactionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignUp)) {
                return false;
            }
            SignUp signUp = (SignUp) other;
            return Intrinsics.e(this.tokenTransactionId, signUp.tokenTransactionId) && Intrinsics.e(this.policyTransactionId, signUp.policyTransactionId);
        }

        public int hashCode() {
            return (this.tokenTransactionId.hashCode() * 31) + this.policyTransactionId.hashCode();
        }

        public String toString() {
            return "SignUp(tokenTransactionId=" + this.tokenTransactionId + ", policyTransactionId=" + this.policyTransactionId + ")";
        }
    }
}
