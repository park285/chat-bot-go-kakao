package com.kakaopay.account.sameci.switching.presentation;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.kakaopay.account.sameci.switching.presentation.i, reason: from toString */
/* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u0012B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/kakaopay/account/sameci/switching/presentation/i;", "", "Lly0/c;", "Lcom/kakaopay/account/sameci/switching/presentation/i$a;", "services", "", "availableDuplicatedAccount", "<init>", "(Lly0/c;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lly0/c;", "b", "()Lly0/c;", "Z", "()Z", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UnavailableConditionUiState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final ly0.c<UnavailableServiceUiState> services;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean availableDuplicatedAccount;

    /* JADX INFO: renamed from: com.kakaopay.account.sameci.switching.presentation.i$a, reason: from toString */
    /* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/kakaopay/account/sameci/switching/presentation/i$a;", "", "", "serviceCode", "serviceName", "reason", "solution", "linkUrl", "linkText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getServiceCode", "b", "c", "d", "e", "getLinkUrl", "f", "getLinkText", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UnavailableServiceUiState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String serviceCode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String serviceName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String reason;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String solution;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String linkUrl;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final String linkText;

        public UnavailableServiceUiState(String str, String str2, String str3, String str4, String str5, String str6) {
            Intrinsics.j(str, "serviceCode");
            Intrinsics.j(str2, "serviceName");
            Intrinsics.j(str3, "reason");
            Intrinsics.j(str4, "solution");
            Intrinsics.j(str5, "linkUrl");
            Intrinsics.j(str6, "linkText");
            this.serviceCode = str;
            this.serviceName = str2;
            this.reason = str3;
            this.solution = str4;
            this.linkUrl = str5;
            this.linkText = str6;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getServiceName() {
            return this.serviceName;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSolution() {
            return this.solution;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnavailableServiceUiState)) {
                return false;
            }
            UnavailableServiceUiState unavailableServiceUiState = (UnavailableServiceUiState) other;
            return Intrinsics.e(this.serviceCode, unavailableServiceUiState.serviceCode) && Intrinsics.e(this.serviceName, unavailableServiceUiState.serviceName) && Intrinsics.e(this.reason, unavailableServiceUiState.reason) && Intrinsics.e(this.solution, unavailableServiceUiState.solution) && Intrinsics.e(this.linkUrl, unavailableServiceUiState.linkUrl) && Intrinsics.e(this.linkText, unavailableServiceUiState.linkText);
        }

        public int hashCode() {
            return (((((((((this.serviceCode.hashCode() * 31) + this.serviceName.hashCode()) * 31) + this.reason.hashCode()) * 31) + this.solution.hashCode()) * 31) + this.linkUrl.hashCode()) * 31) + this.linkText.hashCode();
        }

        public String toString() {
            return "UnavailableServiceUiState(serviceCode=" + this.serviceCode + ", serviceName=" + this.serviceName + ", reason=" + this.reason + ", solution=" + this.solution + ", linkUrl=" + this.linkUrl + ", linkText=" + this.linkText + ")";
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UnavailableConditionUiState() {
        ly0.c cVar = null;
        this(cVar, false, 3, cVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAvailableDuplicatedAccount() {
        return this.availableDuplicatedAccount;
    }

    public final ly0.c<UnavailableServiceUiState> b() {
        return this.services;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnavailableConditionUiState)) {
            return false;
        }
        UnavailableConditionUiState unavailableConditionUiState = (UnavailableConditionUiState) other;
        return Intrinsics.e(this.services, unavailableConditionUiState.services) && this.availableDuplicatedAccount == unavailableConditionUiState.availableDuplicatedAccount;
    }

    public int hashCode() {
        return (this.services.hashCode() * 31) + Boolean.hashCode(this.availableDuplicatedAccount);
    }

    public String toString() {
        return "UnavailableConditionUiState(services=" + this.services + ", availableDuplicatedAccount=" + this.availableDuplicatedAccount + ")";
    }

    public UnavailableConditionUiState(ly0.c<UnavailableServiceUiState> cVar, boolean z) {
        Intrinsics.j(cVar, "services");
        this.services = cVar;
        this.availableDuplicatedAccount = z;
    }

    public /* synthetic */ UnavailableConditionUiState(ly0.c cVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ly0.a.k(CollectionsKt.emptyList()) : cVar, (i & 2) != 0 ? false : z);
    }
}
