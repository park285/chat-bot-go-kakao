package com.kakaopay.account.sdk.login;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p90.PayAccountEntity;

/* JADX INFO: compiled from: PayOAuthException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/kakaopay/account/sdk/login/PayOAuthAccountMoreException;", "Lcom/kakaopay/account/sdk/login/PayOAuthException;", "", "tokenTransactionId", "", "Lp90/c;", "accountList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "N", "Ljava/lang/String;", "getTokenTransactionId", "O", "Ljava/util/List;", "getAccountList", "()Ljava/util/List;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayOAuthAccountMoreException extends PayOAuthException {

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final String tokenTransactionId;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
    public final List<PayAccountEntity> accountList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayOAuthAccountMoreException(String str, List<PayAccountEntity> list) {
        super(null);
        Intrinsics.j(str, "tokenTransactionId");
        Intrinsics.j(list, "accountList");
        this.tokenTransactionId = str;
        this.accountList = list;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayOAuthAccountMoreException)) {
            return false;
        }
        PayOAuthAccountMoreException payOAuthAccountMoreException = (PayOAuthAccountMoreException) other;
        return Intrinsics.e(this.tokenTransactionId, payOAuthAccountMoreException.tokenTransactionId) && Intrinsics.e(this.accountList, payOAuthAccountMoreException.accountList);
    }

    public int hashCode() {
        return (this.tokenTransactionId.hashCode() * 31) + this.accountList.hashCode();
    }

    public String toString() {
        return "PayOAuthAccountMoreException(tokenTransactionId=" + this.tokenTransactionId + ", accountList=" + this.accountList + ")";
    }
}
