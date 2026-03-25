package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import Py0.c;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i;
import en.d;
import iq.EnumC2825b;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: PlusVideo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b/\b\u0007\u0018\u0000 O2\u00020\u0001:\u0002(OBc\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eBg\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010 J\r\u0010%\u001a\u00020\u0005¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010 R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010)\u0012\u0004\b0\u0010-\u001a\u0004\b/\u0010+R(\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u00101\u0012\u0004\b5\u0010-\u001a\u0004\b2\u0010&\"\u0004\b3\u00104R(\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u00101\u0012\u0004\b7\u0010-\u001a\u0004\b(\u0010&\"\u0004\b6\u00104R\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010)\u0012\u0004\b:\u0010-\u001a\u0004\b9\u0010+R*\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b;\u0010<\u0012\u0004\b@\u0010-\u001a\u0004\b.\u0010=\"\u0004\b>\u0010?R*\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b2\u0010A\u0012\u0004\bF\u0010-\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER*\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010A\u0012\u0004\bI\u0010-\u001a\u0004\bG\u0010C\"\u0004\bH\u0010ER*\u0010\u0010\u001a\u0004\u0018\u00010\u00028F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010)\u0012\u0004\bL\u0010-\u001a\u0004\b8\u0010+\"\u0004\bJ\u0010KR*\u0010\u0011\u001a\u0004\u0018\u00010\u00028F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010)\u0012\u0004\bN\u0010-\u001a\u0004\b;\u0010+\"\u0004\bM\u0010K¨\u0006P"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo;", "Len/d;", "", "thumbnailUrlParam", "videoUrlParam", "", "width", "height", "videoType", "", "live", "playtime", "imageCrop", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "thumbnailUrl", "videoUrl", "LQy0/T0;", "serializationConstructorMarker", "(IIILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "i", "(Ljava/lang/String;)Z", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "k", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "h", "()Z", "", "d", "()F", "isValid", "c", "()I", "j", "a", "Ljava/lang/String;", "getThumbnailUrlParam", "()Ljava/lang/String;", "getThumbnailUrlParam$annotations", "()V", "b", "getVideoUrlParam", "getVideoUrlParam$annotations", "I", "g", "setWidth", "(I)V", "getWidth$annotations", "setHeight", "getHeight$annotations", "e", "getVideoType", "getVideoType$annotations", "f", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setLive", "(Ljava/lang/Boolean;)V", "getLive$annotations", "Ljava/lang/Integer;", "getPlaytime", "()Ljava/lang/Integer;", "setPlaytime", "(Ljava/lang/Integer;)V", "getPlaytime$annotations", "getImageCrop", "setImageCrop", "getImageCrop$annotations", "setThumbnailUrl", "(Ljava/lang/String;)V", "getThumbnailUrl$annotations", "setVideoUrl", "getVideoUrl$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusVideo implements d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int k = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String thumbnailUrlParam;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String videoUrlParam;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int width;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int height;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String videoType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Boolean live;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Integer playtime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Integer imageCrop;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String thumbnailUrl;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String videoUrl;

    /* JADX INFO: compiled from: PlusVideo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusVideo> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusVideo.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusVideo.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusVideo> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusVideo", aVar, 8);
            j0.p("W", true);
            j0.p("H", true);
            j0.p("VTP", true);
            j0.p("LI", true);
            j0.p("PT", true);
            j0.p("SC2", true);
            j0.p("THU", true);
            j0.p("VU", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusVideo deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            String str;
            String str2;
            Integer num;
            int i;
            int i2;
            String str3;
            Boolean bool;
            Integer num2;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i3 = 7;
            if (cVarB.i()) {
                iE = cVarB.e(serialDescriptor, 0);
                int iE2 = cVarB.e(serialDescriptor, 1);
                Y0 y0 = Y0.a;
                String str4 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                Boolean bool2 = (Boolean) cVarB.y(serialDescriptor, 3, i.a, (Object) null);
                X x = X.a;
                Integer num3 = (Integer) cVarB.y(serialDescriptor, 4, x, (Object) null);
                Integer num4 = (Integer) cVarB.y(serialDescriptor, 5, x, (Object) null);
                String str5 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                str = (String) cVarB.y(serialDescriptor, 7, y0, (Object) null);
                str2 = str5;
                num = num4;
                bool = bool2;
                num2 = num3;
                str3 = str4;
                i = iE2;
                i2 = 255;
            } else {
                boolean z = true;
                iE = 0;
                int i4 = 0;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                Boolean bool3 = null;
                Integer num5 = null;
                int iE3 = 0;
                Integer num6 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i3 = 7;
                            break;
                        case 0:
                            i4 |= 1;
                            iE = cVarB.e(serialDescriptor, 0);
                            i3 = 7;
                            break;
                        case 1:
                            iE3 = cVarB.e(serialDescriptor, 1);
                            i4 |= 2;
                            i3 = 7;
                            break;
                        case 2:
                            str8 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str8);
                            i4 |= 4;
                            i3 = 7;
                            break;
                        case 3:
                            bool3 = (Boolean) cVarB.y(serialDescriptor, 3, i.a, bool3);
                            i4 |= 8;
                            i3 = 7;
                            break;
                        case 4:
                            num5 = (Integer) cVarB.y(serialDescriptor, 4, X.a, num5);
                            i4 |= 16;
                            break;
                        case 5:
                            num6 = (Integer) cVarB.y(serialDescriptor, 5, X.a, num6);
                            i4 |= 32;
                            break;
                        case 6:
                            str7 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str7);
                            i4 |= 64;
                            break;
                        case 7:
                            str6 = (String) cVarB.y(serialDescriptor, i3, Y0.a, str6);
                            i4 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                str = str6;
                str2 = str7;
                num = num6;
                i = iE3;
                i2 = i4;
                str3 = str8;
                bool = bool3;
                num2 = num5;
            }
            int i5 = iE;
            cVarB.c(serialDescriptor);
            return new PlusVideo(i2, i5, i, str3, bool, num2, num, str2, str, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusVideo value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusVideo.k(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = X.a;
            Y0 y0 = Y0.a;
            return new KSerializer[]{kSerializer, kSerializer, Ny0.a.u(y0), Ny0.a.u(i.a), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(y0), Ny0.a.u(y0)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public PlusVideo() {
        this((String) null, (String) null, 0, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, 255, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void k(PlusVideo self, Py0.d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.width != 0) {
            output.l(serialDesc, 0, self.width);
        }
        if (output.o(serialDesc, 1) || self.height != 0) {
            output.l(serialDesc, 1, self.height);
        }
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.videoType, "")) {
            output.z(serialDesc, 2, Y0.a, self.videoType);
        }
        if (output.o(serialDesc, 3) || self.live != null) {
            output.z(serialDesc, 3, i.a, self.live);
        }
        if (output.o(serialDesc, 4) || self.playtime != null) {
            output.z(serialDesc, 4, X.a, self.playtime);
        }
        if (output.o(serialDesc, 5) || self.imageCrop != null) {
            output.z(serialDesc, 5, X.a, self.imageCrop);
        }
        if (output.o(serialDesc, 6) || !Intrinsics.e(self.e(), self.thumbnailUrlParam)) {
            output.z(serialDesc, 6, Y0.a, self.e());
        }
        if (!output.o(serialDesc, 7) && Intrinsics.e(self.f(), self.videoUrlParam)) {
            return;
        }
        output.z(serialDesc, 7, Y0.a, self.f());
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getLive() {
        return this.live;
    }

    public final int c() {
        int iIntValue;
        Integer num = this.playtime;
        if (num == null || (iIntValue = num.intValue()) <= 0) {
            return 0;
        }
        return iIntValue;
    }

    public final float d() {
        int i;
        int i2 = this.width;
        if (i2 == 0 || (i = this.height) == 0) {
            return 1.0f;
        }
        return i2 / i;
    }

    public final String e() {
        String str = this.thumbnailUrl;
        if (str == null || StringsKt__StringsKt.z0(str)) {
            return null;
        }
        return this.thumbnailUrl;
    }

    public final String f() {
        String str = this.videoUrl;
        if (str == null || StringsKt__StringsKt.z0(str)) {
            return null;
        }
        return this.videoUrl;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    public final boolean h() {
        return this.width <= 0 || this.height <= 0;
    }

    public final boolean i(String videoType) {
        if (videoType == null) {
            return false;
        }
        int iHashCode = videoType.hashCode();
        return iHashCode != -1349088399 ? iHashCode != -991745245 ? iHashCode == -942509435 && videoType.equals("kakaotv") : videoType.equals("youtube") : videoType.equals("custom");
    }

    @Override // en.d
    public boolean isValid() {
        return (e() == null || f() == null || !i(this.videoType)) ? false : true;
    }

    public final boolean j() {
        Integer num = this.imageCrop;
        if (num == null) {
            return true;
        }
        Intrinsics.g(num);
        if (num.intValue() > 0) {
            Integer num2 = this.imageCrop;
            Intrinsics.g(num2);
            if (num2.intValue() <= 1) {
                return false;
            }
        }
        return true;
    }

    public /* synthetic */ PlusVideo(int i, int i2, int i3, String str, Boolean bool, Integer num, Integer num2, String str2, String str3, T0 t0) {
        this.thumbnailUrlParam = null;
        this.videoUrlParam = null;
        if ((i & 1) == 0) {
            this.width = 0;
        } else {
            this.width = i2;
        }
        if ((i & 2) == 0) {
            this.height = 0;
        } else {
            this.height = i3;
        }
        if ((i & 4) == 0) {
            this.videoType = "";
        } else {
            this.videoType = str;
        }
        if ((i & 8) == 0) {
            this.live = null;
        } else {
            this.live = bool;
        }
        if ((i & 16) == 0) {
            this.playtime = null;
        } else {
            this.playtime = num;
        }
        if ((i & 32) == 0) {
            this.imageCrop = null;
        } else {
            this.imageCrop = num2;
        }
        if ((i & 64) == 0) {
            this.thumbnailUrl = null;
        } else {
            this.thumbnailUrl = str2;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.videoUrl = null;
        } else {
            this.videoUrl = str3;
        }
    }

    public PlusVideo(String str, String str2, int i, int i2, String str3, Boolean bool, Integer num, Integer num2) {
        this.thumbnailUrlParam = str;
        this.videoUrlParam = str2;
        this.width = i;
        this.height = i2;
        this.videoType = str3;
        this.live = bool;
        this.playtime = num;
        this.imageCrop = num2;
        this.thumbnailUrl = str;
        this.videoUrl = str2;
    }

    public /* synthetic */ PlusVideo(String str, String str2, int i, int i2, String str3, Boolean bool, Integer num, Integer num2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? null : bool, (i3 & 64) != 0 ? null : num, (i3 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : num2);
    }
}
