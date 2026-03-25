package com.kakaopay.account.sameci.switching.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bq\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/kakaopay/account/sameci/switching/presentation/f;", "", "b", "a", "c", "Lcom/kakaopay/account/sameci/switching/presentation/f$a;", "Lcom/kakaopay/account/sameci/switching/presentation/f$b;", "Lcom/kakaopay/account/sameci/switching/presentation/f$c;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface f {

    /* JADX INFO: renamed from: com.kakaopay.account.sameci.switching.presentation.f$a, reason: from toString */
    /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/kakaopay/account/sameci/switching/presentation/f$a;", "Lcom/kakaopay/account/sameci/switching/presentation/f;", "", "fromAccount", "fromAccountProfileUrl", "toAccount", "toAccountProfileUrl", "", "isKakaoForceDeactivated", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "d", "e", "Z", "()Z", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Available implements f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String fromAccount;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String fromAccountProfileUrl;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String toAccount;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String toAccountProfileUrl;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean isKakaoForceDeactivated;

        public Available(String str, String str2, String str3, String str4, boolean z) {
            Intrinsics.j(str, "fromAccount");
            Intrinsics.j(str2, "fromAccountProfileUrl");
            Intrinsics.j(str3, "toAccount");
            Intrinsics.j(str4, "toAccountProfileUrl");
            this.fromAccount = str;
            this.fromAccountProfileUrl = str2;
            this.toAccount = str3;
            this.toAccountProfileUrl = str4;
            this.isKakaoForceDeactivated = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFromAccount() {
            return this.fromAccount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFromAccountProfileUrl() {
            return this.fromAccountProfileUrl;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getToAccount() {
            return this.toAccount;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getToAccountProfileUrl() {
            return this.toAccountProfileUrl;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsKakaoForceDeactivated() {
            return this.isKakaoForceDeactivated;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Available)) {
                return false;
            }
            Available available = (Available) other;
            return Intrinsics.e(this.fromAccount, available.fromAccount) && Intrinsics.e(this.fromAccountProfileUrl, available.fromAccountProfileUrl) && Intrinsics.e(this.toAccount, available.toAccount) && Intrinsics.e(this.toAccountProfileUrl, available.toAccountProfileUrl) && this.isKakaoForceDeactivated == available.isKakaoForceDeactivated;
        }

        public int hashCode() {
            return (((((((this.fromAccount.hashCode() * 31) + this.fromAccountProfileUrl.hashCode()) * 31) + this.toAccount.hashCode()) * 31) + this.toAccountProfileUrl.hashCode()) * 31) + Boolean.hashCode(this.isKakaoForceDeactivated);
        }

        public String toString() {
            return "Available(fromAccount=" + this.fromAccount + ", fromAccountProfileUrl=" + this.fromAccountProfileUrl + ", toAccount=" + this.toAccount + ", toAccountProfileUrl=" + this.toAccountProfileUrl + ", isKakaoForceDeactivated=" + this.isKakaoForceDeactivated + ")";
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakaopay/account/sameci/switching/presentation/f$b;", "Lcom/kakaopay/account/sameci/switching/presentation/f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class b implements f {
        public static final b a = new b();

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -2040816741;
        }

        public String toString() {
            return "Init";
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakaopay/account/sameci/switching/presentation/f$c;", "Lcom/kakaopay/account/sameci/switching/presentation/f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class c implements f {
        public static final c a = new c();

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -710525083;
        }

        public String toString() {
            return "Unavailable";
        }
    }
}
