package com.kakao.talk.featureconfig.model;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.c0;
import Qy0.f;
import com.kakao.talk.featureconfig.model.ExpiringMediaControlPolicy;
import com.kakao.talk.featureconfig.model.TargetUser;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.i;
import kotlin.collections.w;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import ry0.InterfaceC3123c;

/* JADX INFO: compiled from: ExpiringMediaConfig.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002@&BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fBs\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b*\u0010+\u001a\u0004\b(\u0010)R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b/\u0010+\u001a\u0004\b.\u0010\u001eR&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0083\u0004¢\u0006\f\n\u0004\b(\u00100\u0012\u0004\b1\u0010+R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u00103\u0012\u0004\b6\u0010+\u001a\u0004\b4\u00105R&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u00108\u0012\u0004\b:\u0010+\u001a\u0004\b2\u00109R \u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010-\u0012\u0004\b<\u0010+\u001a\u0004\b;\u0010\u001eR\"\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010-\u0012\u0004\b>\u0010+\u001a\u0004\b=\u0010\u001eR\u0011\u0010?\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b7\u0010\u001e¨\u0006A"}, d2 = {"Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "LrA/c;", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;", "alertConfig", "", "profileImage", "", "_profileTitle", "Lcom/kakao/talk/featureconfig/model/TargetUser;", "targetUser", "", "alertOffVersion", "publishedAt", "redirectUrl", "<init>", "(Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;Ljava/lang/String;Ljava/util/Map;Lcom/kakao/talk/featureconfig/model/TargetUser;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;Ljava/lang/String;Ljava/util/Map;Lcom/kakao/talk/featureconfig/model/TargetUser;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;", "c", "()Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;", "getAlertConfig$annotations", "()V", "b", "Ljava/lang/String;", "getProfileImage", "getProfileImage$annotations", "Ljava/util/Map;", "get_profileTitle$annotations", "d", "Lcom/kakao/talk/featureconfig/model/TargetUser;", "f", "()Lcom/kakao/talk/featureconfig/model/TargetUser;", "getTargetUser$annotations", "e", "Ljava/util/List;", "()Ljava/util/List;", "getAlertOffVersion$annotations", "getPublishedAt", "getPublishedAt$annotations", "getRedirectUrl", "getRedirectUrl$annotations", "profileTitle", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExpiringMediaConfig implements InterfaceC3123c {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;

    @JvmField
    public static final KSerializer<Object>[] i;
    public static final ExpiringMediaConfig j;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final ExpiringMediaControlPolicy alertConfig;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String profileImage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Map<String, String> _profileTitle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final TargetUser targetUser;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> alertOffVersion;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String publishedAt;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String redirectUrl;

    /* JADX INFO: compiled from: ExpiringMediaConfig.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "serializer", "()Lkotlinx/serialization/KSerializer;", "DEFAULT", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "a", "()Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ExpiringMediaConfig a() {
            return ExpiringMediaConfig.j;
        }

        public final KSerializer<ExpiringMediaConfig> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConfig.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/featureconfig/model/ExpiringMediaConfig.$serializer", "LQy0/N;", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ExpiringMediaConfig> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.featureconfig.model.ExpiringMediaConfig", aVar, 7);
            j0.p("alert_config", false);
            j0.p("profile_image", false);
            j0.p("profile_title", false);
            j0.p("target_user", false);
            j0.p("alert_off_version", false);
            j0.p("published_at", false);
            j0.p("redirect_url", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ExpiringMediaConfig deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            ExpiringMediaControlPolicy expiringMediaControlPolicy;
            String str2;
            Map map;
            TargetUser targetUser;
            List list;
            String str3;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = ExpiringMediaConfig.i;
            int i2 = 6;
            int i3 = 5;
            ExpiringMediaControlPolicy expiringMediaControlPolicy2 = null;
            if (cVarB.i()) {
                ExpiringMediaControlPolicy expiringMediaControlPolicy3 = (ExpiringMediaControlPolicy) cVarB.s(serialDescriptor, 0, ExpiringMediaControlPolicy.a.a, (Object) null);
                String strH = cVarB.h(serialDescriptor, 1);
                Map map2 = (Map) cVarB.s(serialDescriptor, 2, cVarArr[2], (Object) null);
                TargetUser targetUser2 = (TargetUser) cVarB.s(serialDescriptor, 3, TargetUser.a.a, (Object) null);
                List list2 = (List) cVarB.s(serialDescriptor, 4, cVarArr[4], (Object) null);
                String strH2 = cVarB.h(serialDescriptor, 5);
                list = list2;
                expiringMediaControlPolicy = expiringMediaControlPolicy3;
                str = (String) cVarB.y(serialDescriptor, 6, Y0.a, (Object) null);
                str3 = strH2;
                targetUser = targetUser2;
                i = 127;
                map = map2;
                str2 = strH;
            } else {
                boolean z = true;
                int i4 = 0;
                String str4 = null;
                String strH3 = null;
                Map map3 = null;
                TargetUser targetUser3 = null;
                List list3 = null;
                String strH4 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i3 = 5;
                            break;
                        case 0:
                            expiringMediaControlPolicy2 = (ExpiringMediaControlPolicy) cVarB.s(serialDescriptor, 0, ExpiringMediaControlPolicy.a.a, expiringMediaControlPolicy2);
                            i4 |= 1;
                            i2 = 6;
                            i3 = 5;
                            break;
                        case 1:
                            strH3 = cVarB.h(serialDescriptor, 1);
                            i4 |= 2;
                            break;
                        case 2:
                            map3 = (Map) cVarB.s(serialDescriptor, 2, cVarArr[2], map3);
                            i4 |= 4;
                            break;
                        case 3:
                            targetUser3 = (TargetUser) cVarB.s(serialDescriptor, 3, TargetUser.a.a, targetUser3);
                            i4 |= 8;
                            break;
                        case 4:
                            list3 = (List) cVarB.s(serialDescriptor, 4, cVarArr[4], list3);
                            i4 |= 16;
                            break;
                        case 5:
                            strH4 = cVarB.h(serialDescriptor, i3);
                            i4 |= 32;
                            break;
                        case 6:
                            str4 = (String) cVarB.y(serialDescriptor, i2, Y0.a, str4);
                            i4 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i4;
                str = str4;
                expiringMediaControlPolicy = expiringMediaControlPolicy2;
                str2 = strH3;
                map = map3;
                targetUser = targetUser3;
                list = list3;
                str3 = strH4;
            }
            cVarB.c(serialDescriptor);
            return new ExpiringMediaConfig(i, expiringMediaControlPolicy, str2, map, targetUser, list, str3, str, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ExpiringMediaConfig value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ExpiringMediaConfig.g(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = ExpiringMediaConfig.i;
            KSerializer<?> kSerializer = Y0.a;
            return new KSerializer[]{ExpiringMediaControlPolicy.a.a, kSerializer, kSerializerArr[2], TargetUser.a.a, kSerializerArr[4], kSerializer, Ny0.a.u(kSerializer)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Kp.d.values().length];
            try {
                iArr[Kp.d.Real.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Kp.d.Cbt.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Kp.d.Sandbox.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    static {
        Y0 y0 = Y0.a;
        i = new KSerializer[]{null, null, new c0<>(y0, y0), null, new f<>(y0), null, null};
        ExpiringMediaControlPolicy expiringMediaControlPolicyA = ExpiringMediaControlPolicy.INSTANCE.a();
        int i2 = b.a[Kp.d.INSTANCE.a().ordinal()];
        String str = "https://t1.kakaocdn.net/drawer/config/media_expiration/profile/profile.png";
        if (i2 != 1) {
            if (i2 == 2) {
                str = "https://t1-beta.kakaocdn.net/drawer/config/media_expiration/profile/profile.png";
            } else if (i2 == 3) {
                str = "https://t1-sandbox.kakaocdn.net/drawer/config/media_expiration/profile/profile.png";
            }
        }
        j = new ExpiringMediaConfig(expiringMediaControlPolicyA, str, w.n(new Pair[]{TuplesKt.a("ko", "채팅방 미디어 알림"), TuplesKt.a("en", "Chat Media Alerts"), TuplesKt.a("ja", "トークルームのメディアの通知"), TuplesKt.a("es", "Notificaciones de medios del chat"), TuplesKt.a("de", "Medienbenachrichtigungen im Chatraum"), TuplesKt.a("fr", "Notification des médias du salon de discussion"), TuplesKt.a("it", "Notifiche contenuti multimediali della chat room"), TuplesKt.a("pt", "Notificações de mídia em salas de chat"), TuplesKt.a("in", "Notifikasi Media Ruang Obrolan"), TuplesKt.a("th", "การแจ้งเตือนมีเดียในห้องแชต"), TuplesKt.a("tr", "Sohbet medya bildirimi"), TuplesKt.a("vi", "Thông báo về media trong phòng chat"), TuplesKt.a("zh-Hans", "聊天室媒体文件通知"), TuplesKt.a("zh-Hant", "聊天室媒體通知"), TuplesKt.a("ru", "Уведомления о медиа в чате"), TuplesKt.a("ar", "إشعارات وسائط الدردشة")}), new TargetUser(1000L, i.listOf(252L)), CollectionsKt.emptyList(), String.valueOf(System.currentTimeMillis()), (String) null, 64, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ ExpiringMediaConfig(int i2, ExpiringMediaControlPolicy expiringMediaControlPolicy, String str, Map map, TargetUser targetUser, List list, String str2, String str3, T0 t0) {
        if (63 != (i2 & 63)) {
            E0.b(i2, 63, a.a.getDescriptor());
        }
        this.alertConfig = expiringMediaControlPolicy;
        this.profileImage = str;
        this._profileTitle = map;
        this.targetUser = targetUser;
        this.alertOffVersion = list;
        this.publishedAt = str2;
        if ((i2 & 64) == 0) {
            this.redirectUrl = null;
        } else {
            this.redirectUrl = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void g(ExpiringMediaConfig self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = i;
        output.B(serialDesc, 0, ExpiringMediaControlPolicy.a.a, self.alertConfig);
        output.n(serialDesc, 1, self.profileImage);
        output.B(serialDesc, 2, pVarArr[2], self._profileTitle);
        output.B(serialDesc, 3, TargetUser.a.a, self.targetUser);
        output.B(serialDesc, 4, pVarArr[4], self.alertOffVersion);
        output.n(serialDesc, 5, self.publishedAt);
        if (!output.o(serialDesc, 6) && self.redirectUrl == null) {
            return;
        }
        output.z(serialDesc, 6, Y0.a, self.redirectUrl);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ExpiringMediaControlPolicy getAlertConfig() {
        return this.alertConfig;
    }

    public final List<String> d() {
        return this.alertOffVersion;
    }

    public final String e() {
        String str = this._profileTitle.get(Locale.getDefault().getLanguage());
        return str == null ? "" : str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiringMediaConfig)) {
            return false;
        }
        ExpiringMediaConfig expiringMediaConfig = (ExpiringMediaConfig) other;
        return Intrinsics.e(this.alertConfig, expiringMediaConfig.alertConfig) && Intrinsics.e(this.profileImage, expiringMediaConfig.profileImage) && Intrinsics.e(this._profileTitle, expiringMediaConfig._profileTitle) && Intrinsics.e(this.targetUser, expiringMediaConfig.targetUser) && Intrinsics.e(this.alertOffVersion, expiringMediaConfig.alertOffVersion) && Intrinsics.e(this.publishedAt, expiringMediaConfig.publishedAt) && Intrinsics.e(this.redirectUrl, expiringMediaConfig.redirectUrl);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TargetUser getTargetUser() {
        return this.targetUser;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.alertConfig.hashCode() * 31) + this.profileImage.hashCode()) * 31) + this._profileTitle.hashCode()) * 31) + this.targetUser.hashCode()) * 31) + this.alertOffVersion.hashCode()) * 31) + this.publishedAt.hashCode()) * 31;
        String str = this.redirectUrl;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ExpiringMediaConfig(alertConfig=" + this.alertConfig + ", profileImage=" + this.profileImage + ", _profileTitle=" + this._profileTitle + ", targetUser=" + this.targetUser + ", alertOffVersion=" + this.alertOffVersion + ", publishedAt=" + this.publishedAt + ", redirectUrl=" + this.redirectUrl + ")";
    }

    public ExpiringMediaConfig(ExpiringMediaControlPolicy expiringMediaControlPolicy, String str, Map<String, String> map, TargetUser targetUser, List<String> list, String str2, String str3) {
        Intrinsics.j(expiringMediaControlPolicy, "alertConfig");
        Intrinsics.j(str, "profileImage");
        Intrinsics.j(map, "_profileTitle");
        Intrinsics.j(targetUser, "targetUser");
        Intrinsics.j(list, "alertOffVersion");
        Intrinsics.j(str2, "publishedAt");
        this.alertConfig = expiringMediaControlPolicy;
        this.profileImage = str;
        this._profileTitle = map;
        this.targetUser = targetUser;
        this.alertOffVersion = list;
        this.publishedAt = str2;
        this.redirectUrl = str3;
    }

    public /* synthetic */ ExpiringMediaConfig(ExpiringMediaControlPolicy expiringMediaControlPolicy, String str, Map map, TargetUser targetUser, List list, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(expiringMediaControlPolicy, str, map, targetUser, list, str2, (i2 & 64) != 0 ? null : str3);
    }
}
