package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import Py0.c;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import en.d;
import java.text.NumberFormat;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import r50.h;

/* JADX INFO: compiled from: PlusSocial.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0007\u0018\u0000 62\u00020\u0001:\u00026!BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b'\u0010(\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b)\u0010\"\u0012\u0004\b,\u0010(\u001a\u0004\b*\u0010$\"\u0004\b+\u0010&R*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\"\u0012\u0004\b/\u0010(\u001a\u0004\b-\u0010$\"\u0004\b.\u0010&R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\"\u0012\u0004\b2\u0010(\u001a\u0004\b0\u0010$\"\u0004\b1\u0010&R*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010\"\u0012\u0004\b5\u0010(\u001a\u0004\b3\u0010$\"\u0004\b4\u0010&¨\u00067"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;", "Len/d;", "", "like", "comment", "share", "view", "subscribe", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "socialType", "d", "(I)I", "c", "maxCount", "", "e", "(I)[I", "", "isValid", "()Z", "a", "Ljava/lang/Integer;", "getLike", "()Ljava/lang/Integer;", "setLike", "(Ljava/lang/Integer;)V", "getLike$annotations", "()V", "b", "getComment", "setComment", "getComment$annotations", "getShare", "setShare", "getShare$annotations", "getView", "setView", "getView$annotations", "getSubscribe", "setSubscribe", "getSubscribe$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PlusSocial implements d {

    @JvmField
    public static final int i = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Integer like;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Integer comment;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Integer share;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Integer view;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Integer subscribe;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;
    public static final int g = 100000000;
    public static final int h = 10000;

    @JvmField
    public static final int j = 1;

    @JvmField
    public static final int k = 2;

    @JvmField
    public static final int l = 3;

    @JvmField
    public static final int m = 4;

    @JvmField
    public static final int n = 5;

    /* JADX INFO: compiled from: PlusSocial.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial$Companion;", "", "<init>", "()V", "", "count", "", "a", "(I)Ljava/lang/String;", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;", "serializer", "()Lkotlinx/serialization/KSerializer;", "uk", "I", "man", "SOCIAL_TYPE_NONE", "SOCIAL_TYPE_LIKE", "SOCIAL_TYPE_COMMENT", "SOCIAL_TYPE_SHARE", "SOCIAL_TYPE_VIEW", "SOCIAL_TYPE_SUBSCRIBE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final String a(int count) {
            if (!h.a.c()) {
                if (count >= 1000000) {
                    int i = count / 1000000;
                    int i2 = (count - (1000000 * i)) / 100000;
                    if (i2 == 0) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                        String str = String.format("%s%s", Arrays.copyOf(new Object[]{NumberFormat.getIntegerInstance().format(i), "M"}, 2));
                        Intrinsics.i(str, "format(...)");
                        return str;
                    }
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                    String str2 = String.format("%s.%s%s", Arrays.copyOf(new Object[]{NumberFormat.getIntegerInstance().format(i), Integer.valueOf(i2), "M"}, 3));
                    Intrinsics.i(str2, "format(...)");
                    return str2;
                }
                if (count < 1000) {
                    return String.valueOf(count);
                }
                int i3 = count / 1000;
                int i4 = (count - (1000 * i3)) / 100;
                if (i4 == 0) {
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.a;
                    String str3 = String.format("%s%s", Arrays.copyOf(new Object[]{NumberFormat.getIntegerInstance().format(i3), "K"}, 2));
                    Intrinsics.i(str3, "format(...)");
                    return str3;
                }
                StringCompanionObject stringCompanionObject4 = StringCompanionObject.a;
                String str4 = String.format("%s.%s%s", Arrays.copyOf(new Object[]{NumberFormat.getIntegerInstance().format(i3), Integer.valueOf(i4), "K"}, 3));
                Intrinsics.i(str4, "format(...)");
                return str4;
            }
            if (count >= PlusSocial.g) {
                int i5 = count / PlusSocial.g;
                int i6 = (count - (PlusSocial.g * i5)) / 10000000;
                if (i6 == 0) {
                    StringCompanionObject stringCompanionObject5 = StringCompanionObject.a;
                    String str5 = String.format("%s%s", Arrays.copyOf(new Object[]{NumberFormat.getIntegerInstance().format(i5), "억"}, 2));
                    Intrinsics.i(str5, "format(...)");
                    return str5;
                }
                StringCompanionObject stringCompanionObject6 = StringCompanionObject.a;
                String str6 = String.format("%s.%s%s", Arrays.copyOf(new Object[]{NumberFormat.getIntegerInstance().format(i5), Integer.valueOf(i6), "억"}, 3));
                Intrinsics.i(str6, "format(...)");
                return str6;
            }
            if (count < PlusSocial.h) {
                return count >= 1000 ? NumberFormat.getIntegerInstance().format(count) : String.valueOf(count);
            }
            int i7 = count / PlusSocial.h;
            int i8 = (count - (PlusSocial.h * i7)) / 1000;
            if (i8 == 0 || i7 / 1000 > 0) {
                StringCompanionObject stringCompanionObject7 = StringCompanionObject.a;
                String str7 = String.format("%s%s", Arrays.copyOf(new Object[]{NumberFormat.getIntegerInstance().format(i7), "만"}, 2));
                Intrinsics.i(str7, "format(...)");
                return str7;
            }
            StringCompanionObject stringCompanionObject8 = StringCompanionObject.a;
            String str8 = String.format("%s.%s%s", Arrays.copyOf(new Object[]{NumberFormat.getIntegerInstance().format(i7), Integer.valueOf(i8), "만"}, 3));
            Intrinsics.i(str8, "format(...)");
            return str8;
        }

        public final KSerializer<PlusSocial> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: PlusSocial.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusSocial.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusSocial> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusSocial", aVar, 5);
            j0.p("LK", true);
            j0.p("CM", true);
            j0.p("SH", true);
            j0.p("VC", true);
            j0.p("SB", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusSocial deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            Integer num;
            Integer num2;
            Integer num3;
            Integer num4;
            Integer num5;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            Integer num6 = null;
            if (cVarB.i()) {
                X x = X.a;
                Integer num7 = (Integer) cVarB.y(serialDescriptor, 0, x, (Object) null);
                Integer num8 = (Integer) cVarB.y(serialDescriptor, 1, x, (Object) null);
                Integer num9 = (Integer) cVarB.y(serialDescriptor, 2, x, (Object) null);
                Integer num10 = (Integer) cVarB.y(serialDescriptor, 3, x, (Object) null);
                num5 = (Integer) cVarB.y(serialDescriptor, 4, x, (Object) null);
                num4 = num10;
                i = 31;
                num3 = num9;
                num2 = num8;
                num = num7;
            } else {
                boolean z = true;
                int i2 = 0;
                Integer num11 = null;
                Integer num12 = null;
                Integer num13 = null;
                Integer num14 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        num6 = (Integer) cVarB.y(serialDescriptor, 0, X.a, num6);
                        i2 |= 1;
                    } else if (iU == 1) {
                        num11 = (Integer) cVarB.y(serialDescriptor, 1, X.a, num11);
                        i2 |= 2;
                    } else if (iU == 2) {
                        num12 = (Integer) cVarB.y(serialDescriptor, 2, X.a, num12);
                        i2 |= 4;
                    } else if (iU == 3) {
                        num13 = (Integer) cVarB.y(serialDescriptor, 3, X.a, num13);
                        i2 |= 8;
                    } else {
                        if (iU != 4) {
                            throw new UnknownFieldException(iU);
                        }
                        num14 = (Integer) cVarB.y(serialDescriptor, 4, X.a, num14);
                        i2 |= 16;
                    }
                }
                i = i2;
                num = num6;
                num2 = num11;
                num3 = num12;
                num4 = num13;
                num5 = num14;
            }
            cVarB.c(serialDescriptor);
            return new PlusSocial(i, num, num2, num3, num4, num5, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusSocial value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusSocial.f(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            X x = X.a;
            return new KSerializer[]{Ny0.a.u(x), Ny0.a.u(x), Ny0.a.u(x), Ny0.a.u(x), Ny0.a.u(x)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public PlusSocial() {
        this((Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 31, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void f(PlusSocial self, Py0.d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.like != null) {
            output.z(serialDesc, 0, X.a, self.like);
        }
        if (output.o(serialDesc, 1) || self.comment != null) {
            output.z(serialDesc, 1, X.a, self.comment);
        }
        if (output.o(serialDesc, 2) || self.share != null) {
            output.z(serialDesc, 2, X.a, self.share);
        }
        if (output.o(serialDesc, 3) || self.view != null) {
            output.z(serialDesc, 3, X.a, self.view);
        }
        if (!output.o(serialDesc, 4) && self.subscribe == null) {
            return;
        }
        output.z(serialDesc, 4, X.a, self.subscribe);
    }

    public final int c(int socialType) {
        Integer num;
        if (socialType == j) {
            Integer num2 = this.like;
            if (num2 != null) {
                return num2.intValue();
            }
            return 0;
        }
        if (socialType == k) {
            Integer num3 = this.comment;
            if (num3 != null) {
                return num3.intValue();
            }
            return 0;
        }
        if (socialType == l) {
            Integer num4 = this.share;
            if (num4 != null) {
                return num4.intValue();
            }
            return 0;
        }
        if (socialType == m) {
            Integer num5 = this.view;
            if (num5 != null) {
                return num5.intValue();
            }
            return 0;
        }
        if (socialType != n || (num = this.subscribe) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final int d(int socialType) {
        if (socialType == j) {
            return 2131231862;
        }
        if (socialType == k) {
            return 2131231864;
        }
        if (socialType == l) {
            return 2131231865;
        }
        if (socialType == m) {
            return 2131231866;
        }
        return socialType == n ? 2131231861 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] e(int r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L7
            r0 = 5
            if (r6 <= r0) goto L7
            r5 = 0
            return r5
        L7:
            int[] r0 = new int[r6]
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r6) goto L14
            int r3 = com.kakao.talk.bubble.plusleverage.model.component.PlusSocial.i
            r0[r2] = r3
            int r2 = r2 + 1
            goto Lb
        L14:
            if (r6 <= 0) goto L28
            java.lang.Integer r2 = r5.like
            if (r2 == 0) goto L1f
            int r2 = r2.intValue()
            goto L20
        L1f:
            r2 = r1
        L20:
            if (r2 <= 0) goto L28
            int r2 = com.kakao.talk.bubble.plusleverage.model.component.PlusSocial.j
            r0[r1] = r2
            r2 = 1
            goto L29
        L28:
            r2 = r1
        L29:
            if (r2 >= r6) goto L3e
            java.lang.Integer r3 = r5.comment
            if (r3 == 0) goto L34
            int r3 = r3.intValue()
            goto L35
        L34:
            r3 = r1
        L35:
            if (r3 <= 0) goto L3e
            int r3 = r2 + 1
            int r4 = com.kakao.talk.bubble.plusleverage.model.component.PlusSocial.k
            r0[r2] = r4
            r2 = r3
        L3e:
            if (r2 >= r6) goto L53
            java.lang.Integer r3 = r5.share
            if (r3 == 0) goto L49
            int r3 = r3.intValue()
            goto L4a
        L49:
            r3 = r1
        L4a:
            if (r3 <= 0) goto L53
            int r3 = r2 + 1
            int r4 = com.kakao.talk.bubble.plusleverage.model.component.PlusSocial.l
            r0[r2] = r4
            r2 = r3
        L53:
            if (r2 >= r6) goto L68
            java.lang.Integer r3 = r5.view
            if (r3 == 0) goto L5e
            int r3 = r3.intValue()
            goto L5f
        L5e:
            r3 = r1
        L5f:
            if (r3 <= 0) goto L68
            int r3 = r2 + 1
            int r4 = com.kakao.talk.bubble.plusleverage.model.component.PlusSocial.m
            r0[r2] = r4
            r2 = r3
        L68:
            if (r2 >= r6) goto L78
            java.lang.Integer r5 = r5.subscribe
            if (r5 == 0) goto L72
            int r1 = r5.intValue()
        L72:
            if (r1 <= 0) goto L78
            int r5 = com.kakao.talk.bubble.plusleverage.model.component.PlusSocial.n
            r0[r2] = r5
        L78:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.plusleverage.model.component.PlusSocial.e(int):int[]");
    }

    @Override // en.d
    public boolean isValid() {
        IntIterator intIteratorF;
        int[] iArrE = e(3);
        if (iArrE == null || (intIteratorF = ArrayIteratorsKt.f(iArrE)) == null) {
            return false;
        }
        while (true) {
            boolean z = false;
            while (intIteratorF.hasNext()) {
                int iIntValue = ((Number) intIteratorF.next()).intValue();
                if (z || c(iIntValue) > 0) {
                    z = true;
                }
            }
            return z;
        }
    }

    public /* synthetic */ PlusSocial(int i2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, T0 t0) {
        if ((i2 & 1) == 0) {
            this.like = null;
        } else {
            this.like = num;
        }
        if ((i2 & 2) == 0) {
            this.comment = null;
        } else {
            this.comment = num2;
        }
        if ((i2 & 4) == 0) {
            this.share = null;
        } else {
            this.share = num3;
        }
        if ((i2 & 8) == 0) {
            this.view = null;
        } else {
            this.view = num4;
        }
        if ((i2 & 16) == 0) {
            this.subscribe = null;
        } else {
            this.subscribe = num5;
        }
    }

    public PlusSocial(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.like = num;
        this.comment = num2;
        this.share = num3;
        this.view = num4;
        this.subscribe = num5;
    }

    public /* synthetic */ PlusSocial(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2, (i2 & 4) != 0 ? null : num3, (i2 & 8) != 0 ? null : num4, (i2 & 16) != 0 ? null : num5);
    }
}
