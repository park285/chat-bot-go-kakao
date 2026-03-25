package com.kakaopay.account.sdk.login.data.net.response;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import com.kakaopay.account.sdk.login.data.net.response.PayAccountIdResponse;
import com.kakaopay.account.sdk.login.data.net.response.PayTokenTransactionResponse;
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

/* JADX INFO: compiled from: PayFakeAccountResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002\u0012'B/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b&\u0010!\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionsResponse;", "", "", "seen0", "Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionResponse;", "tokenTransaction", "Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountIdResponse;", "payAccount", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILcom/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionResponse;Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountIdResponse;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionsResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionResponse;", "getTokenTransaction", "()Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionResponse;", "getTokenTransaction$annotations", "()V", "b", "Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountIdResponse;", "getPayAccount", "()Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountIdResponse;", "getPayAccount$annotations", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayTokenTransactionsResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final PayTokenTransactionResponse tokenTransaction;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final PayAccountIdResponse payAccount;

    /* JADX INFO: compiled from: PayFakeAccountResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionsResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionsResponse;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PayTokenTransactionsResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PayFakeAccountResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionsResponse.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionsResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionsResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sdk/login/data/net/response/PayTokenTransactionsResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PayTokenTransactionsResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakaopay.account.sdk.login.data.net.response.PayTokenTransactionsResponse", aVar, 2);
            j0.p("token_transaction", false);
            j0.p("pay_account", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PayTokenTransactionsResponse deserialize(Decoder decoder) throws UnknownFieldException {
            PayTokenTransactionResponse payTokenTransactionResponse;
            PayAccountIdResponse payAccountIdResponse;
            int i;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            T0 t0 = null;
            if (cVarB.i()) {
                payTokenTransactionResponse = (PayTokenTransactionResponse) cVarB.s(serialDescriptor, 0, PayTokenTransactionResponse.a.a, (Object) null);
                payAccountIdResponse = (PayAccountIdResponse) cVarB.s(serialDescriptor, 1, PayAccountIdResponse.a.a, (Object) null);
                i = 3;
            } else {
                boolean z = true;
                int i2 = 0;
                payTokenTransactionResponse = null;
                PayAccountIdResponse payAccountIdResponse2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        payTokenTransactionResponse = (PayTokenTransactionResponse) cVarB.s(serialDescriptor, 0, PayTokenTransactionResponse.a.a, payTokenTransactionResponse);
                        i2 |= 1;
                    } else {
                        if (iU != 1) {
                            throw new UnknownFieldException(iU);
                        }
                        payAccountIdResponse2 = (PayAccountIdResponse) cVarB.s(serialDescriptor, 1, PayAccountIdResponse.a.a, payAccountIdResponse2);
                        i2 |= 2;
                    }
                }
                payAccountIdResponse = payAccountIdResponse2;
                i = i2;
            }
            cVarB.c(serialDescriptor);
            return new PayTokenTransactionsResponse(i, payTokenTransactionResponse, payAccountIdResponse, t0);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PayTokenTransactionsResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PayTokenTransactionsResponse.a(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{PayTokenTransactionResponse.a.a, PayAccountIdResponse.a.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PayTokenTransactionsResponse(int i, PayTokenTransactionResponse payTokenTransactionResponse, PayAccountIdResponse payAccountIdResponse, T0 t0) {
        if (3 != (i & 3)) {
            E0.b(i, 3, a.a.getDescriptor());
        }
        this.tokenTransaction = payTokenTransactionResponse;
        this.payAccount = payAccountIdResponse;
    }

    @JvmStatic
    public static final /* synthetic */ void a(PayTokenTransactionsResponse self, d output, SerialDescriptor serialDesc) {
        output.B(serialDesc, 0, PayTokenTransactionResponse.a.a, self.tokenTransaction);
        output.B(serialDesc, 1, PayAccountIdResponse.a.a, self.payAccount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayTokenTransactionsResponse)) {
            return false;
        }
        PayTokenTransactionsResponse payTokenTransactionsResponse = (PayTokenTransactionsResponse) other;
        return Intrinsics.e(this.tokenTransaction, payTokenTransactionsResponse.tokenTransaction) && Intrinsics.e(this.payAccount, payTokenTransactionsResponse.payAccount);
    }

    public int hashCode() {
        return (this.tokenTransaction.hashCode() * 31) + this.payAccount.hashCode();
    }

    public String toString() {
        return "PayTokenTransactionsResponse(tokenTransaction=" + this.tokenTransaction + ", payAccount=" + this.payAccount + ")";
    }
}
