package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Tm.b;
import java.text.NumberFormat;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import r50.h;

/* JADX INFO: compiled from: Social.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002>\u0019BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010*\u0012\u0004\b/\u00100\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010*\u0012\u0004\b3\u00100\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010*\u0012\u0004\b6\u00100\u001a\u0004\b4\u0010,\"\u0004\b5\u0010.R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010*\u0012\u0004\b9\u00100\u001a\u0004\b7\u0010,\"\u0004\b8\u0010.R*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b:\u0010*\u0012\u0004\b=\u00100\u001a\u0004\b;\u0010,\"\u0004\b<\u0010.¨\u0006?"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/Social;", "LTm/b;", "", "like", "comment", "share", "view", "subscribe", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/bubble/leverage/model/component/Social;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "socialType", "b", "(I)I", "a", "maxCount", "", "c", "(I)[I", "", "isValid", "()Z", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getLike", "()Ljava/lang/Integer;", "setLike", "(Ljava/lang/Integer;)V", "getLike$annotations", "()V", "getComment", "setComment", "getComment$annotations", "getShare", "setShare", "getShare$annotations", "getView", "setView", "getView$annotations", "e", "getSubscribe", "setSubscribe", "getSubscribe$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class Social implements b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public Integer like;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public Integer comment;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public Integer share;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Integer view;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Integer subscribe;

    /* JADX INFO: compiled from: Social.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/Social$Companion;", "", "<init>", "()V", "", "count", "", "b", "(I)Ljava/lang/String;", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/Social;", "serializer", "()Lkotlinx/serialization/KSerializer;", "unit", "unitMark", "a", "(IILjava/lang/String;)Ljava/lang/String;", "HUNDRED_MILLION", "I", "TEN_THOUSAND", "MILLION", "THOUSAND", "SOCIAL_TYPE_NONE", "SOCIAL_TYPE_LIKE", "SOCIAL_TYPE_COMMENT", "SOCIAL_TYPE_SHARE", "SOCIAL_TYPE_VIEW", "SOCIAL_TYPE_SUBSCRIBE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(int count, int unit, String unitMark) {
            int i = count / unit;
            int i2 = (count - (i * unit)) / (unit / 10);
            if (i2 == 0) {
                return NumberFormat.getIntegerInstance().format(i) + unitMark;
            }
            return NumberFormat.getIntegerInstance().format(i) + "." + i2 + unitMark;
        }

        @JvmStatic
        public final String b(int count) {
            if (!h.a.c()) {
                return count >= 1000000 ? a(count, 1000000, "M") : count >= 1000 ? a(count, 1000, "K") : String.valueOf(count);
            }
            if (count >= 100000000) {
                return a(count, 100000000, "억");
            }
            if (count >= 10000) {
                return a(count, 10000, "만");
            }
            if (count < 1000) {
                return String.valueOf(count);
            }
            String str = NumberFormat.getIntegerInstance().format(count);
            Intrinsics.i(str, "format(...)");
            return str;
        }

        public final KSerializer<Social> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Social.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/leverage/model/component/Social.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/leverage/model/component/Social;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/leverage/model/component/Social;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/leverage/model/component/Social;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<Social> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.leverage.model.component.Social", aVar, 5);
            j0.p("LK", true);
            j0.p("CM", true);
            j0.p("SH", true);
            j0.p("VC", true);
            j0.p("SB", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Social deserialize(Decoder decoder) throws UnknownFieldException {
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
            return new Social(i, num, num2, num3, num4, num5, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, Social value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            Social.d(value, dVarB, serialDescriptor);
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

    public Social() {
        this((Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 31, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void d(Social self, d output, SerialDescriptor serialDesc) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        if (output.o(serialDesc, 0) || (num5 = self.like) == null || num5.intValue() != 0) {
            output.z(serialDesc, 0, X.a, self.like);
        }
        if (output.o(serialDesc, 1) || (num4 = self.comment) == null || num4.intValue() != 0) {
            output.z(serialDesc, 1, X.a, self.comment);
        }
        if (output.o(serialDesc, 2) || (num3 = self.share) == null || num3.intValue() != 0) {
            output.z(serialDesc, 2, X.a, self.share);
        }
        if (output.o(serialDesc, 3) || (num2 = self.view) == null || num2.intValue() != 0) {
            output.z(serialDesc, 3, X.a, self.view);
        }
        if (output.o(serialDesc, 4) || (num = self.subscribe) == null || num.intValue() != 0) {
            output.z(serialDesc, 4, X.a, self.subscribe);
        }
    }

    public final int a(int socialType) {
        Integer num;
        if (socialType == 1) {
            Integer num2 = this.like;
            if (num2 != null) {
                return num2.intValue();
            }
            return 0;
        }
        if (socialType == 2) {
            Integer num3 = this.comment;
            if (num3 != null) {
                return num3.intValue();
            }
            return 0;
        }
        if (socialType == 3) {
            Integer num4 = this.share;
            if (num4 != null) {
                return num4.intValue();
            }
            return 0;
        }
        if (socialType != 4) {
            if (socialType == 5 && (num = this.subscribe) != null) {
                return num.intValue();
            }
            return 0;
        }
        Integer num5 = this.view;
        if (num5 != null) {
            return num5.intValue();
        }
        return 0;
    }

    public final int b(int socialType) {
        if (socialType == 1) {
            return 2131231862;
        }
        if (socialType == 2) {
            return 2131231864;
        }
        if (socialType == 3) {
            return 2131231865;
        }
        if (socialType != 4) {
            return socialType != 5 ? 0 : 2131231861;
        }
        return 2131231866;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] c(int r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L70
            r0 = 5
            if (r7 <= r0) goto L7
            goto L70
        L7:
            int[] r1 = new int[r7]
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r7) goto L12
            r1[r3] = r2
            int r3 = r3 + 1
            goto Lb
        L12:
            if (r7 <= 0) goto L24
            java.lang.Integer r3 = r6.like
            if (r3 == 0) goto L1d
            int r3 = r3.intValue()
            goto L1e
        L1d:
            r3 = r2
        L1e:
            if (r3 <= 0) goto L24
            r3 = 1
            r1[r2] = r3
            goto L25
        L24:
            r3 = r2
        L25:
            if (r3 >= r7) goto L39
            java.lang.Integer r4 = r6.comment
            if (r4 == 0) goto L30
            int r4 = r4.intValue()
            goto L31
        L30:
            r4 = r2
        L31:
            if (r4 <= 0) goto L39
            int r4 = r3 + 1
            r5 = 2
            r1[r3] = r5
            r3 = r4
        L39:
            if (r3 >= r7) goto L4d
            java.lang.Integer r4 = r6.share
            if (r4 == 0) goto L44
            int r4 = r4.intValue()
            goto L45
        L44:
            r4 = r2
        L45:
            if (r4 <= 0) goto L4d
            int r4 = r3 + 1
            r5 = 3
            r1[r3] = r5
            r3 = r4
        L4d:
            if (r3 >= r7) goto L61
            java.lang.Integer r4 = r6.view
            if (r4 == 0) goto L58
            int r4 = r4.intValue()
            goto L59
        L58:
            r4 = r2
        L59:
            if (r4 <= 0) goto L61
            int r4 = r3 + 1
            r5 = 4
            r1[r3] = r5
            r3 = r4
        L61:
            if (r3 >= r7) goto L6f
            java.lang.Integer r6 = r6.subscribe
            if (r6 == 0) goto L6b
            int r2 = r6.intValue()
        L6b:
            if (r2 <= 0) goto L6f
            r1[r3] = r0
        L6f:
            return r1
        L70:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.model.component.Social.c(int):int[]");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Social)) {
            return false;
        }
        Social social = (Social) other;
        return Intrinsics.e(this.like, social.like) && Intrinsics.e(this.comment, social.comment) && Intrinsics.e(this.share, social.share) && Intrinsics.e(this.view, social.view) && Intrinsics.e(this.subscribe, social.subscribe);
    }

    public int hashCode() {
        Integer num = this.like;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.comment;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.share;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.view;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.subscribe;
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    @Override // Tm.b
    public boolean isValid() {
        IntIterator intIteratorF;
        int[] iArrC = c(3);
        if (iArrC == null || (intIteratorF = ArrayIteratorsKt.f(iArrC)) == null) {
            return false;
        }
        while (true) {
            boolean z = false;
            while (intIteratorF.hasNext()) {
                int iIntValue = ((Number) intIteratorF.next()).intValue();
                if (z || a(iIntValue) > 0) {
                    z = true;
                }
            }
            return z;
        }
    }

    public String toString() {
        return "Social(like=" + this.like + ", comment=" + this.comment + ", share=" + this.share + ", view=" + this.view + ", subscribe=" + this.subscribe + ")";
    }

    public /* synthetic */ Social(int i, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, T0 t0) {
        this.like = (i & 1) == 0 ? 0 : num;
        if ((i & 2) == 0) {
            this.comment = 0;
        } else {
            this.comment = num2;
        }
        if ((i & 4) == 0) {
            this.share = 0;
        } else {
            this.share = num3;
        }
        if ((i & 8) == 0) {
            this.view = 0;
        } else {
            this.view = num4;
        }
        if ((i & 16) == 0) {
            this.subscribe = 0;
        } else {
            this.subscribe = num5;
        }
    }

    public Social(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.like = num;
        this.comment = num2;
        this.share = num3;
        this.view = num4;
        this.subscribe = num5;
    }

    public /* synthetic */ Social(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0 : num, (i & 2) != 0 ? 0 : num2, (i & 4) != 0 ? 0 : num3, (i & 8) != 0 ? 0 : num4, (i & 16) != 0 ? 0 : num5);
    }
}
