package com.kakaopay.account.sdk.login.data.model;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Ry0.z;
import com.kakaopay.account.sdk.login.data.model.PayTokenEntity;
import iq.EnumC2825b;
import java.util.Arrays;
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

/* JADX INFO: compiled from: PaySubAppTokenEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002\u0018=Bk\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010\"\u0012\u0004\b)\u0010&\u001a\u0004\b(\u0010$R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b-\u0010&\u001a\u0004\b,\u0010\u001bR \u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010+\u0012\u0004\b0\u0010&\u001a\u0004\b/\u0010\u001bR \u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u0010+\u0012\u0004\b3\u0010&\u001a\u0004\b2\u0010\u001bR \u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010+\u0012\u0004\b6\u0010&\u001a\u0004\b5\u0010\u001bR \u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u0010+\u0012\u0004\b9\u0010&\u001a\u0004\b8\u0010\u001bR\"\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010+\u0012\u0004\b<\u0010&\u001a\u0004\b;\u0010\u001b¨\u0006>"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/model/PaySubAppTokenEntity;", "", "", "seen0", "Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;", "payAccessToken", "refreshToken", "", "userAgent", "xPayUuid", "deviceUuid", "mainDeviceAppUuid", "mainDeviceUuid", "deviceName", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakaopay/account/sdk/login/data/model/PaySubAppTokenEntity;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;", "getPayAccessToken", "()Lcom/kakaopay/account/sdk/login/data/model/PayTokenEntity;", "getPayAccessToken$annotations", "()V", "b", "getRefreshToken", "getRefreshToken$annotations", "c", "Ljava/lang/String;", "getUserAgent", "getUserAgent$annotations", "d", "getXPayUuid", "getXPayUuid$annotations", "e", "getDeviceUuid", "getDeviceUuid$annotations", "f", "getMainDeviceAppUuid", "getMainDeviceAppUuid$annotations", "g", "getMainDeviceUuid", "getMainDeviceUuid$annotations", "h", "getDeviceName", "getDeviceName$annotations", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaySubAppTokenEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final PayTokenEntity payAccessToken;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final PayTokenEntity refreshToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String userAgent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String xPayUuid;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String deviceUuid;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String mainDeviceAppUuid;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String mainDeviceUuid;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String deviceName;

    /* JADX INFO: compiled from: PaySubAppTokenEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/model/PaySubAppTokenEntity$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sdk/login/data/model/PaySubAppTokenEntity;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PaySubAppTokenEntity> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PaySubAppTokenEntity.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sdk/login/data/model/PaySubAppTokenEntity.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sdk/login/data/model/PaySubAppTokenEntity;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sdk/login/data/model/PaySubAppTokenEntity;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sdk/login/data/model/PaySubAppTokenEntity;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PaySubAppTokenEntity> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakaopay.account.sdk.login.data.model.PaySubAppTokenEntity", aVar, 8);
            j0.p("payAccessToken", false);
            j0.w(new z(new String[]{"a"}) { // from class: com.kakaopay.account.sdk.login.data.model.PaySubAppTokenEntity.a.a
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
            j0.w(new z(new String[]{"b"}) { // from class: com.kakaopay.account.sdk.login.data.model.PaySubAppTokenEntity.a.a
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
            j0.p("userAgent", false);
            j0.w(new z(new String[]{"c"}) { // from class: com.kakaopay.account.sdk.login.data.model.PaySubAppTokenEntity.a.a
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
            j0.p("xPayUuid", false);
            j0.w(new z(new String[]{"d"}) { // from class: com.kakaopay.account.sdk.login.data.model.PaySubAppTokenEntity.a.a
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
            j0.p("deviceUuid", false);
            j0.w(new z(new String[]{"e"}) { // from class: com.kakaopay.account.sdk.login.data.model.PaySubAppTokenEntity.a.a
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
            j0.p("mainDeviceAppUuid", false);
            j0.w(new z(new String[]{"f"}) { // from class: com.kakaopay.account.sdk.login.data.model.PaySubAppTokenEntity.a.a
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
            j0.p("mainDeviceUuid", false);
            j0.w(new z(new String[]{"g"}) { // from class: com.kakaopay.account.sdk.login.data.model.PaySubAppTokenEntity.a.a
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
            j0.p("deviceName", false);
            j0.w(new z(new String[]{"h"}) { // from class: com.kakaopay.account.sdk.login.data.model.PaySubAppTokenEntity.a.a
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
        public final PaySubAppTokenEntity deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            PayTokenEntity payTokenEntity;
            PayTokenEntity payTokenEntity2;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i2 = 7;
            PayTokenEntity payTokenEntity3 = null;
            if (cVarB.i()) {
                PayTokenEntity.a aVar = PayTokenEntity.a.a;
                PayTokenEntity payTokenEntity4 = (PayTokenEntity) cVarB.s(serialDescriptor, 0, aVar, (Object) null);
                PayTokenEntity payTokenEntity5 = (PayTokenEntity) cVarB.s(serialDescriptor, 1, aVar, (Object) null);
                String strH = cVarB.h(serialDescriptor, 2);
                String strH2 = cVarB.h(serialDescriptor, 3);
                String strH3 = cVarB.h(serialDescriptor, 4);
                String strH4 = cVarB.h(serialDescriptor, 5);
                String strH5 = cVarB.h(serialDescriptor, 6);
                payTokenEntity2 = payTokenEntity5;
                str = (String) cVarB.y(serialDescriptor, 7, Y0.a, (Object) null);
                str6 = strH5;
                str5 = strH4;
                str3 = strH2;
                str4 = strH3;
                str2 = strH;
                i = 255;
                payTokenEntity = payTokenEntity4;
            } else {
                boolean z = true;
                int i3 = 0;
                String str7 = null;
                PayTokenEntity payTokenEntity6 = null;
                String strH6 = null;
                String strH7 = null;
                String strH8 = null;
                String strH9 = null;
                String strH10 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i2 = 7;
                            break;
                        case 0:
                            payTokenEntity3 = (PayTokenEntity) cVarB.s(serialDescriptor, 0, PayTokenEntity.a.a, payTokenEntity3);
                            i3 |= 1;
                            i2 = 7;
                            break;
                        case 1:
                            payTokenEntity6 = (PayTokenEntity) cVarB.s(serialDescriptor, 1, PayTokenEntity.a.a, payTokenEntity6);
                            i3 |= 2;
                            i2 = 7;
                            break;
                        case 2:
                            strH6 = cVarB.h(serialDescriptor, 2);
                            i3 |= 4;
                            break;
                        case 3:
                            strH7 = cVarB.h(serialDescriptor, 3);
                            i3 |= 8;
                            break;
                        case 4:
                            strH8 = cVarB.h(serialDescriptor, 4);
                            i3 |= 16;
                            break;
                        case 5:
                            strH9 = cVarB.h(serialDescriptor, 5);
                            i3 |= 32;
                            break;
                        case 6:
                            strH10 = cVarB.h(serialDescriptor, 6);
                            i3 |= 64;
                            break;
                        case 7:
                            str7 = (String) cVarB.y(serialDescriptor, i2, Y0.a, str7);
                            i3 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i3;
                str = str7;
                payTokenEntity = payTokenEntity3;
                payTokenEntity2 = payTokenEntity6;
                str2 = strH6;
                str3 = strH7;
                str4 = strH8;
                str5 = strH9;
                str6 = strH10;
            }
            cVarB.c(serialDescriptor);
            return new PaySubAppTokenEntity(i, payTokenEntity, payTokenEntity2, str2, str3, str4, str5, str6, str, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PaySubAppTokenEntity value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PaySubAppTokenEntity.a(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            PayTokenEntity.a aVar = PayTokenEntity.a.a;
            return new KSerializer[]{aVar, aVar, kSerializer, kSerializer, kSerializer, kSerializer, kSerializer, kSerializerU};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PaySubAppTokenEntity(int i, PayTokenEntity payTokenEntity, PayTokenEntity payTokenEntity2, String str, String str2, String str3, String str4, String str5, String str6, T0 t0) {
        if (255 != (i & 255)) {
            E0.b(i, 255, a.a.getDescriptor());
        }
        this.payAccessToken = payTokenEntity;
        this.refreshToken = payTokenEntity2;
        this.userAgent = str;
        this.xPayUuid = str2;
        this.deviceUuid = str3;
        this.mainDeviceAppUuid = str4;
        this.mainDeviceUuid = str5;
        this.deviceName = str6;
    }

    @JvmStatic
    public static final /* synthetic */ void a(PaySubAppTokenEntity self, d output, SerialDescriptor serialDesc) {
        PayTokenEntity.a aVar = PayTokenEntity.a.a;
        output.B(serialDesc, 0, aVar, self.payAccessToken);
        output.B(serialDesc, 1, aVar, self.refreshToken);
        output.n(serialDesc, 2, self.userAgent);
        output.n(serialDesc, 3, self.xPayUuid);
        output.n(serialDesc, 4, self.deviceUuid);
        output.n(serialDesc, 5, self.mainDeviceAppUuid);
        output.n(serialDesc, 6, self.mainDeviceUuid);
        output.z(serialDesc, 7, Y0.a, self.deviceName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaySubAppTokenEntity)) {
            return false;
        }
        PaySubAppTokenEntity paySubAppTokenEntity = (PaySubAppTokenEntity) other;
        return Intrinsics.e(this.payAccessToken, paySubAppTokenEntity.payAccessToken) && Intrinsics.e(this.refreshToken, paySubAppTokenEntity.refreshToken) && Intrinsics.e(this.userAgent, paySubAppTokenEntity.userAgent) && Intrinsics.e(this.xPayUuid, paySubAppTokenEntity.xPayUuid) && Intrinsics.e(this.deviceUuid, paySubAppTokenEntity.deviceUuid) && Intrinsics.e(this.mainDeviceAppUuid, paySubAppTokenEntity.mainDeviceAppUuid) && Intrinsics.e(this.mainDeviceUuid, paySubAppTokenEntity.mainDeviceUuid) && Intrinsics.e(this.deviceName, paySubAppTokenEntity.deviceName);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.payAccessToken.hashCode() * 31) + this.refreshToken.hashCode()) * 31) + this.userAgent.hashCode()) * 31) + this.xPayUuid.hashCode()) * 31) + this.deviceUuid.hashCode()) * 31) + this.mainDeviceAppUuid.hashCode()) * 31) + this.mainDeviceUuid.hashCode()) * 31;
        String str = this.deviceName;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PaySubAppTokenEntity(payAccessToken=" + this.payAccessToken + ", refreshToken=" + this.refreshToken + ", userAgent=" + this.userAgent + ", xPayUuid=" + this.xPayUuid + ", deviceUuid=" + this.deviceUuid + ", mainDeviceAppUuid=" + this.mainDeviceAppUuid + ", mainDeviceUuid=" + this.mainDeviceUuid + ", deviceName=" + this.deviceName + ")";
    }
}
