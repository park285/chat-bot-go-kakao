package com.kakaopay.account.sdk.login.data.model;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import Qy0.i;
import Ry0.z;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakaopay.account.sdk.login.data.model.PayTokenEntity;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: PayIndependenceTokenEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b \b\u0087\b\u0018\u0000 H2\u00020\u0001:\u0002IHBC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rBY\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001cJ\u001d\u0010!\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u000e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010$JR\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b)\u0010$J\u001a\u0010,\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b1\u00102\u001a\u0004\b0\u0010(R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b7\u00102\u001a\u0004\b5\u00106R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u00104\u0012\u0004\b:\u00102\u001a\u0004\b9\u00106R(\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b;\u0010<\u0012\u0004\b?\u00102\u001a\u0004\b\b\u0010\u001c\"\u0004\b=\u0010>R(\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b@\u0010<\u0012\u0004\bB\u00102\u001a\u0004\b\t\u0010\u001c\"\u0004\bA\u0010>R&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bC\u0010D\u0012\u0004\bG\u00102\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "Landroid/os/Parcelable;", "", "payAccountId", "Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;", "accessToken", "refreshToken", "", "isAuthLogin", "isFakeLogin", "", "policyTrigger", "<init>", "(Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;ZZLjava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;ZZLjava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "m", "(Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "k", "()Z", "l", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "b", "(Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;ZZLjava/util/List;)Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "C", "Ljava/lang/String;", "getPayAccountId", "getPayAccountId$annotations", "()V", "D", "Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;", "h", "()Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;", "getAccessToken$annotations", "E", "j", "getRefreshToken$annotations", "F", "Z", "setAuthLogin", "(Z)V", "isAuthLogin$annotations", "G", "setFakeLogin", "isFakeLogin$annotations", "H", "Ljava/util/List;", "i", "()Ljava/util/List;", "getPolicyTrigger$annotations", "Companion", "a", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayIndependenceTokenEntity implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final String payAccountId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final PayTokenEntity accessToken;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final PayTokenEntity refreshToken;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public boolean isAuthLogin;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public boolean isFakeLogin;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final List<String> policyTrigger;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int I = 8;
    public static final Parcelable.Creator<PayIndependenceTokenEntity> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] J = {null, null, null, null, null, new f<>(Y0.a)};

    /* JADX INFO: compiled from: PayIndependenceTokenEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PayIndependenceTokenEntity> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PayIndependenceTokenEntity.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PayIndependenceTokenEntity> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity", aVar, 6);
            j0.p("payAccountId", false);
            j0.w(new z(new String[]{"a"}) { // from class: com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity.a.a
                public final /* synthetic */ String[] a;

                {
                    Intrinsics.j(strArr, "names");
                    this.a = strArr;
                }

                public final /* synthetic */ Class annotationType() {
                    return z.class;
                }

                public final boolean equals(Object obj) {
                    return (obj instanceof z) && Arrays.equals(names(), ((z) obj).names());
                }

                public final int hashCode() {
                    return Arrays.hashCode(this.a) ^ 397397176;
                }

                public final /* synthetic */ String[] names() {
                    return this.a;
                }

                public final String toString() {
                    return "@kotlinx.serialization.json.JsonNames(names=" + Arrays.toString(this.a) + ")";
                }
            });
            j0.p("accessToken", false);
            j0.w(new z(new String[]{"b"}) { // from class: com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity.a.a
                public final /* synthetic */ String[] a;

                {
                    Intrinsics.j(strArr, "names");
                    this.a = strArr;
                }

                public final /* synthetic */ Class annotationType() {
                    return z.class;
                }

                public final boolean equals(Object obj) {
                    return (obj instanceof z) && Arrays.equals(names(), ((z) obj).names());
                }

                public final int hashCode() {
                    return Arrays.hashCode(this.a) ^ 397397176;
                }

                public final /* synthetic */ String[] names() {
                    return this.a;
                }

                public final String toString() {
                    return "@kotlinx.serialization.json.JsonNames(names=" + Arrays.toString(this.a) + ")";
                }
            });
            j0.p("refreshToken", false);
            j0.w(new z(new String[]{"c"}) { // from class: com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity.a.a
                public final /* synthetic */ String[] a;

                {
                    Intrinsics.j(strArr, "names");
                    this.a = strArr;
                }

                public final /* synthetic */ Class annotationType() {
                    return z.class;
                }

                public final boolean equals(Object obj) {
                    return (obj instanceof z) && Arrays.equals(names(), ((z) obj).names());
                }

                public final int hashCode() {
                    return Arrays.hashCode(this.a) ^ 397397176;
                }

                public final /* synthetic */ String[] names() {
                    return this.a;
                }

                public final String toString() {
                    return "@kotlinx.serialization.json.JsonNames(names=" + Arrays.toString(this.a) + ")";
                }
            });
            j0.p("isAuthLogin", true);
            j0.w(new z(new String[]{"d"}) { // from class: com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity.a.a
                public final /* synthetic */ String[] a;

                {
                    Intrinsics.j(strArr, "names");
                    this.a = strArr;
                }

                public final /* synthetic */ Class annotationType() {
                    return z.class;
                }

                public final boolean equals(Object obj) {
                    return (obj instanceof z) && Arrays.equals(names(), ((z) obj).names());
                }

                public final int hashCode() {
                    return Arrays.hashCode(this.a) ^ 397397176;
                }

                public final /* synthetic */ String[] names() {
                    return this.a;
                }

                public final String toString() {
                    return "@kotlinx.serialization.json.JsonNames(names=" + Arrays.toString(this.a) + ")";
                }
            });
            j0.p("isFakeLogin", true);
            j0.w(new z(new String[]{"e"}) { // from class: com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity.a.a
                public final /* synthetic */ String[] a;

                {
                    Intrinsics.j(strArr, "names");
                    this.a = strArr;
                }

                public final /* synthetic */ Class annotationType() {
                    return z.class;
                }

                public final boolean equals(Object obj) {
                    return (obj instanceof z) && Arrays.equals(names(), ((z) obj).names());
                }

                public final int hashCode() {
                    return Arrays.hashCode(this.a) ^ 397397176;
                }

                public final /* synthetic */ String[] names() {
                    return this.a;
                }

                public final String toString() {
                    return "@kotlinx.serialization.json.JsonNames(names=" + Arrays.toString(this.a) + ")";
                }
            });
            j0.p("policyTrigger", true);
            j0.w(new z(new String[]{"f"}) { // from class: com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity.a.a
                public final /* synthetic */ String[] a;

                {
                    Intrinsics.j(strArr, "names");
                    this.a = strArr;
                }

                public final /* synthetic */ Class annotationType() {
                    return z.class;
                }

                public final boolean equals(Object obj) {
                    return (obj instanceof z) && Arrays.equals(names(), ((z) obj).names());
                }

                public final int hashCode() {
                    return Arrays.hashCode(this.a) ^ 397397176;
                }

                public final /* synthetic */ String[] names() {
                    return this.a;
                }

                public final String toString() {
                    return "@kotlinx.serialization.json.JsonNames(names=" + Arrays.toString(this.a) + ")";
                }
            });
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PayIndependenceTokenEntity deserialize(Decoder decoder) throws UnknownFieldException {
            boolean z;
            boolean z2;
            int i;
            String str;
            PayTokenEntity payTokenEntity;
            PayTokenEntity payTokenEntity2;
            List list;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PayIndependenceTokenEntity.J;
            if (cVarB.i()) {
                String strH = cVarB.h(serialDescriptor, 0);
                PayTokenEntity.a aVar = PayTokenEntity.a.a;
                PayTokenEntity payTokenEntity3 = (PayTokenEntity) cVarB.s(serialDescriptor, 1, aVar, (Object) null);
                PayTokenEntity payTokenEntity4 = (PayTokenEntity) cVarB.s(serialDescriptor, 2, aVar, (Object) null);
                boolean zC = cVarB.C(serialDescriptor, 3);
                boolean zC2 = cVarB.C(serialDescriptor, 4);
                list = (List) cVarB.s(serialDescriptor, 5, cVarArr[5], (Object) null);
                str = strH;
                z = zC;
                z2 = zC2;
                payTokenEntity2 = payTokenEntity4;
                i = 63;
                payTokenEntity = payTokenEntity3;
            } else {
                boolean z3 = true;
                boolean zC3 = false;
                int i2 = 0;
                String strH2 = null;
                PayTokenEntity payTokenEntity5 = null;
                PayTokenEntity payTokenEntity6 = null;
                List list2 = null;
                boolean zC4 = false;
                while (z3) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z3 = false;
                            continue;
                        case 0:
                            strH2 = cVarB.h(serialDescriptor, 0);
                            i2 |= 1;
                            continue;
                        case 1:
                            payTokenEntity5 = (PayTokenEntity) cVarB.s(serialDescriptor, 1, PayTokenEntity.a.a, payTokenEntity5);
                            i2 |= 2;
                            break;
                        case 2:
                            payTokenEntity6 = (PayTokenEntity) cVarB.s(serialDescriptor, 2, PayTokenEntity.a.a, payTokenEntity6);
                            i2 |= 4;
                            break;
                        case 3:
                            zC3 = cVarB.C(serialDescriptor, 3);
                            i2 |= 8;
                            break;
                        case 4:
                            zC4 = cVarB.C(serialDescriptor, 4);
                            i2 |= 16;
                            break;
                        case 5:
                            list2 = (List) cVarB.s(serialDescriptor, 5, cVarArr[5], list2);
                            i2 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                z = zC3;
                z2 = zC4;
                i = i2;
                str = strH2;
                payTokenEntity = payTokenEntity5;
                payTokenEntity2 = payTokenEntity6;
                list = list2;
            }
            cVarB.c(serialDescriptor);
            return new PayIndependenceTokenEntity(i, str, payTokenEntity, payTokenEntity2, z, z2, list, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PayIndependenceTokenEntity value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PayIndependenceTokenEntity.m(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = PayIndependenceTokenEntity.J[5];
            PayTokenEntity.a aVar = PayTokenEntity.a.a;
            i iVar = i.a;
            return new KSerializer[]{Y0.a, aVar, aVar, iVar, iVar, kSerializer};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: PayIndependenceTokenEntity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<PayIndependenceTokenEntity> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PayIndependenceTokenEntity createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.j(parcel, "parcel");
            String string = parcel.readString();
            Parcelable.Creator<PayTokenEntity> creator = PayTokenEntity.CREATOR;
            PayTokenEntity payTokenEntityCreateFromParcel = creator.createFromParcel(parcel);
            PayTokenEntity payTokenEntityCreateFromParcel2 = creator.createFromParcel(parcel);
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
            return new PayIndependenceTokenEntity(string, payTokenEntityCreateFromParcel, payTokenEntityCreateFromParcel2, z2, parcel.readInt() == 0 ? z : true, parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PayIndependenceTokenEntity[] newArray(int i) {
            return new PayIndependenceTokenEntity[i];
        }
    }

    public /* synthetic */ PayIndependenceTokenEntity(int i, String str, PayTokenEntity payTokenEntity, PayTokenEntity payTokenEntity2, boolean z, boolean z2, List list, T0 t0) {
        if (7 != (i & 7)) {
            E0.b(i, 7, a.a.getDescriptor());
        }
        this.payAccountId = str;
        this.accessToken = payTokenEntity;
        this.refreshToken = payTokenEntity2;
        if ((i & 8) == 0) {
            this.isAuthLogin = false;
        } else {
            this.isAuthLogin = z;
        }
        if ((i & 16) == 0) {
            this.isFakeLogin = false;
        } else {
            this.isFakeLogin = z2;
        }
        if ((i & 32) == 0) {
            this.policyTrigger = CollectionsKt.emptyList();
        } else {
            this.policyTrigger = list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayIndependenceTokenEntity c(PayIndependenceTokenEntity payIndependenceTokenEntity, String str, PayTokenEntity payTokenEntity, PayTokenEntity payTokenEntity2, boolean z, boolean z2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payIndependenceTokenEntity.payAccountId;
        }
        if ((i & 2) != 0) {
            payTokenEntity = payIndependenceTokenEntity.accessToken;
        }
        if ((i & 4) != 0) {
            payTokenEntity2 = payIndependenceTokenEntity.refreshToken;
        }
        if ((i & 8) != 0) {
            z = payIndependenceTokenEntity.isAuthLogin;
        }
        if ((i & 16) != 0) {
            z2 = payIndependenceTokenEntity.isFakeLogin;
        }
        if ((i & 32) != 0) {
            list = payIndependenceTokenEntity.policyTrigger;
        }
        boolean z3 = z2;
        List list2 = list;
        return payIndependenceTokenEntity.b(str, payTokenEntity, payTokenEntity2, z, z3, list2);
    }

    @JvmStatic
    public static final /* synthetic */ void m(PayIndependenceTokenEntity self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = J;
        output.n(serialDesc, 0, self.payAccountId);
        PayTokenEntity.a aVar = PayTokenEntity.a.a;
        output.B(serialDesc, 1, aVar, self.accessToken);
        output.B(serialDesc, 2, aVar, self.refreshToken);
        if (output.o(serialDesc, 3) || self.isAuthLogin) {
            output.m(serialDesc, 3, self.isAuthLogin);
        }
        if (output.o(serialDesc, 4) || self.isFakeLogin) {
            output.m(serialDesc, 4, self.isFakeLogin);
        }
        if (!output.o(serialDesc, 5) && Intrinsics.e(self.policyTrigger, CollectionsKt.emptyList())) {
            return;
        }
        output.B(serialDesc, 5, pVarArr[5], self.policyTrigger);
    }

    public final PayIndependenceTokenEntity b(String payAccountId, PayTokenEntity accessToken, PayTokenEntity refreshToken, boolean isAuthLogin, boolean isFakeLogin, List<String> policyTrigger) {
        Intrinsics.j(payAccountId, "payAccountId");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(refreshToken, "refreshToken");
        Intrinsics.j(policyTrigger, "policyTrigger");
        return new PayIndependenceTokenEntity(payAccountId, accessToken, refreshToken, isAuthLogin, isFakeLogin, policyTrigger);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayIndependenceTokenEntity)) {
            return false;
        }
        PayIndependenceTokenEntity payIndependenceTokenEntity = (PayIndependenceTokenEntity) other;
        return Intrinsics.e(this.payAccountId, payIndependenceTokenEntity.payAccountId) && Intrinsics.e(this.accessToken, payIndependenceTokenEntity.accessToken) && Intrinsics.e(this.refreshToken, payIndependenceTokenEntity.refreshToken) && this.isAuthLogin == payIndependenceTokenEntity.isAuthLogin && this.isFakeLogin == payIndependenceTokenEntity.isFakeLogin && Intrinsics.e(this.policyTrigger, payIndependenceTokenEntity.policyTrigger);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final PayTokenEntity getAccessToken() {
        return this.accessToken;
    }

    public int hashCode() {
        return (((((((((this.payAccountId.hashCode() * 31) + this.accessToken.hashCode()) * 31) + this.refreshToken.hashCode()) * 31) + Boolean.hashCode(this.isAuthLogin)) * 31) + Boolean.hashCode(this.isFakeLogin)) * 31) + this.policyTrigger.hashCode();
    }

    public final List<String> i() {
        return this.policyTrigger;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final PayTokenEntity getRefreshToken() {
        return this.refreshToken;
    }

    public final boolean k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long expiresAt = this.accessToken.getExpiresAt();
        Duration.Companion companion = Duration.D;
        return jCurrentTimeMillis >= expiresAt - Duration.r(DurationKt.s(12, DurationUnit.HOURS));
    }

    public final boolean l() {
        return System.currentTimeMillis() >= this.refreshToken.getExpiresAt();
    }

    public String toString() {
        return "PayIndependenceTokenEntity(payAccountId=" + this.payAccountId + ", accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", isAuthLogin=" + this.isAuthLogin + ", isFakeLogin=" + this.isFakeLogin + ", policyTrigger=" + this.policyTrigger + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.payAccountId);
        this.accessToken.writeToParcel(dest, flags);
        this.refreshToken.writeToParcel(dest, flags);
        dest.writeInt(this.isAuthLogin ? 1 : 0);
        dest.writeInt(this.isFakeLogin ? 1 : 0);
        dest.writeStringList(this.policyTrigger);
    }

    public PayIndependenceTokenEntity(String str, PayTokenEntity payTokenEntity, PayTokenEntity payTokenEntity2, boolean z, boolean z2, List<String> list) {
        Intrinsics.j(str, "payAccountId");
        Intrinsics.j(payTokenEntity, "accessToken");
        Intrinsics.j(payTokenEntity2, "refreshToken");
        Intrinsics.j(list, "policyTrigger");
        this.payAccountId = str;
        this.accessToken = payTokenEntity;
        this.refreshToken = payTokenEntity2;
        this.isAuthLogin = z;
        this.isFakeLogin = z2;
        this.policyTrigger = list;
    }

    public /* synthetic */ PayIndependenceTokenEntity(String str, PayTokenEntity payTokenEntity, PayTokenEntity payTokenEntity2, boolean z, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, payTokenEntity, payTokenEntity2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? CollectionsKt.emptyList() : list);
    }
}
