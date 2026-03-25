package oq;

import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PushJobFactory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Ljq/k;", "locoReq", "Lfq/g;", "client", "Lqq/e;", "setting", "Llq/F;", "a", "(Ljq/k;Lfq/g;Lqq/e;)Llq/F;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class v {

    /* JADX INFO: compiled from: PushJobFactory.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jq.d.values().length];
            try {
                iArr[jq.d.MSG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jq.d.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[jq.d.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[jq.d.CHGMETA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[jq.d.CHGCHATST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[jq.d.CHANGESVR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[jq.d.VOEVENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[jq.d.CHGMOMETAS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[jq.d.BLSYNC.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[jq.d.SYNCACTION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[jq.d.DECUNREAD.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[jq.d.SYNCCREATE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[jq.d.INVOICE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[jq.d.MINVOICE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[jq.d.SYNCEVENT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[jq.d.SYNCBLIND.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[jq.d.FEED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[jq.d.DELMEM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[jq.d.SYNCMODMSG.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[jq.d.RESTART.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[jq.d.NEWMEM.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[jq.d.SYNCDLMSG.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[jq.d.SYNCMEMT.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[jq.d.SYNCSAFEBT.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[jq.d.SYNCREWR.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[jq.d.KICKED.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[jq.d.KICKOUT.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[jq.d.CHGMCMETA.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[jq.d.CHGLOGMETA.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[jq.d.SYNCJOIN.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[jq.d.LNKDELETED.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[jq.d.SYNCLINKCR.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[jq.d.SYNCLINKUP.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[jq.d.SYNCLINKDL.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[jq.d.LNKUPDATED.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[jq.d.SYNCLINKPF.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[jq.d.SPUSH.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            a = iArr;
        }
    }

    public static final <T> lq.F<T> a(jq.k kVar, Kz0.g gVar, qq.e eVar) {
        Intrinsics.j(kVar, "locoReq");
        Intrinsics.j(gVar, "client");
        Intrinsics.j(eVar, "setting");
        switch (a.a[kVar.getHeader().getMethod().ordinal()]) {
            case 1:
                return new t(kVar, gVar, eVar);
            case 2:
                return new C3029h(kVar, eVar);
            case 3:
                return new o(kVar, eVar);
            case 4:
                return new C3027f(kVar, eVar);
            case 5:
                return new C3024c(kVar, eVar);
            case 6:
                return new C3023b(kVar, eVar);
            case 7:
                return new M(kVar, eVar);
            case 8:
                return new C3028g(kVar, eVar);
            case 9:
                return new C3022a(kVar, eVar);
            case 10:
                return new y(kVar, eVar);
            case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                return new C3030i(kVar, eVar);
            case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                return new C3021A(kVar, eVar);
            case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                return new C3033l(kVar, eVar);
            case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                return new s(kVar, eVar);
            case 15:
                return new C(kVar, eVar);
            case 16:
                return new z(kVar, eVar);
            case 17:
                return new C3032k(kVar, eVar);
            case 18:
                return new C3031j(kVar, eVar);
            case 19:
                return new J(kVar, eVar);
            case 20:
                return new w(kVar, eVar);
            case 21:
                return new u(kVar, eVar);
            case 22:
                return new B(kVar, eVar);
            case 23:
                return new I(kVar, eVar);
            case 24:
                return new L(kVar, eVar);
            case 25:
                return new K(kVar, eVar);
            case 26:
                return new n(kVar, eVar);
            case 27:
                return new C3034m(kVar, eVar);
            case 28:
                return new C3026e(kVar, eVar);
            case 29:
                return new C3025d(kVar, eVar);
            case 30:
                return new D(kVar, eVar);
            case 31:
                return new p(kVar, eVar);
            case 32:
                return new E(kVar, eVar);
            case 33:
                return new H(kVar, eVar);
            case 34:
                return new F(kVar, eVar);
            case 35:
                return new q(kVar, eVar);
            case 36:
                return new G(kVar, eVar);
            case 37:
                return new x(kVar, eVar);
            default:
                throw new UnsupportedOperationException();
        }
    }
}
