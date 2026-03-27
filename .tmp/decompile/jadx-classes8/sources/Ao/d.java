package Ao;

import android.net.Uri;
import android.util.SparseArray;
import bL.v;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.db.model.chatlog.A;
import com.kakao.talk.db.model.chatlog.B;
import com.kakao.talk.db.model.chatlog.C1899a;
import com.kakao.talk.db.model.chatlog.C1900b;
import com.kakao.talk.db.model.chatlog.m;
import com.kakao.talk.db.model.chatlog.n;
import com.kakao.talk.db.model.chatlog.o;
import com.kakao.talk.db.model.chatlog.p;
import com.kakao.talk.db.model.chatlog.q;
import com.kakao.talk.db.model.chatlog.r;
import com.kakao.talk.db.model.chatlog.s;
import com.kakao.talk.db.model.chatlog.t;
import com.kakao.talk.db.model.chatlog.u;
import com.kakao.talk.db.model.chatlog.v;
import com.kakao.talk.db.model.chatlog.w;
import com.kakao.talk.db.model.chatlog.x;
import com.kakao.talk.db.model.chatlog.y;
import com.kakao.talk.db.model.chatlog.z;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChatMessageType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\"\"\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u001d\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0011\"\u0015\u0010\u0015\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0015\u0010\u0017\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014\"\u0015\u0010\u0019\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014\"\u0015\u0010\u001b\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014\"\u0015\u0010\u001d\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0014\"\u0015\u0010\u001f\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0014\"\u0015\u0010!\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b \u0010\u0014\"\u0015\u0010#\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0014¨\u0006$"}, d2 = {"LOp/c;", "Landroid/net/Uri;", "uri", "LbL/v$a;", "l", "(LOp/c;Landroid/net/Uri;)LbL/v$a;", "", "i", "(LOp/c;Landroid/net/Uri;)Z", "b", "(LOp/c;)LOp/c;", "Landroid/util/SparseArray;", "Ljava/lang/Class;", "Lcom/kakao/talk/db/model/chatlog/c;", "a", "Landroid/util/SparseArray;", "clazzMap", "(LOp/c;)Ljava/lang/Class;", "clazz", "d", "(LOp/c;)Z", "isFeedType", "c", "isEmoticonType", "k", "isTranslateType", "h", "isReactionType", "e", "isMediaType", "g", "isPhotoType", "f", "isMultiContentType", "j", "isThreadPreviewVisibleType", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d {
    public static final SparseArray<Class<? extends com.kakao.talk.db.model.chatlog.c>> a;

    /* JADX INFO: compiled from: ChatMessageType.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Op.c.values().length];
            try {
                iArr[Op.c.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Op.c.Category.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Op.c.PartnerECommerceNoticeFeed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Op.c.PartnerStoreNoticeFeed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Op.c.ChannelAuthenticationNoticeFeed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Op.c.OpenLinkV1SeparatorFeed.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Op.c.ChatLogStoreNoticeFeed.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Op.c.ECommerceNoticeFeed.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Op.c.OpenLinkIllegalBlind.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Op.c.DeletedAll.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Op.c.AlimtalkSpamFeed.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Op.c.PNCFeed.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Op.c.SecretChatInSecureFeed.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[Op.c.SecretChatWelcomeFeed.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[Op.c.LostChatLogsFeed.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[Op.c.SpamFeed.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[Op.c.LastRead.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[Op.c.KakaoLink.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[Op.c.TimeLine.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[Op.c.Feed.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[Op.c.Text.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[Op.c.Photo.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[Op.c.Video.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[Op.c.Contact.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[Op.c.Audio.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[Op.c.AnimatedEmoticon.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[Op.c.DigitalItemGift.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[Op.c.Link.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[Op.c.OldLocation.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[Op.c.Avatar.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[Op.c.Sticker.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[Op.c.Schedule.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[Op.c.Vote.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[Op.c.CJ20121212.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[Op.c.Location.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[Op.c.Profile.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[Op.c.File.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[Op.c.AnimatedSticker.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[Op.c.Nudge.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[Op.c.Spritecon.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[Op.c.SharpSearch.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[Op.c.Post.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[Op.c.AnimatedStickerEx.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[Op.c.Reply.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[Op.c.MultiPhoto.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[Op.c.Mvoip.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[Op.c.VoxRoom.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[Op.c.Leverage.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[Op.c.Alimtalk.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr[Op.c.PlusLeverage.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr[Op.c.Plus.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr[Op.c.PlusEvent.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr[Op.c.PlusViral.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr[Op.c.ScheduleForOpenLink.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr[Op.c.VoteForOpenLink.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr[Op.c.PostForOpenLink.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr[Op.c.Universal.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr[Op.c.UniversalAlimtalk.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr[Op.c.OpenChatMarketWelcomeFeed.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr[Op.c.OpenChatMarketWelcomeMessage.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static {
        SparseArray<Class<? extends com.kakao.talk.db.model.chatlog.c>> sparseArray = new SparseArray<>(Op.c.getEntries().size());
        for (Op.c cVar : Op.c.getEntries()) {
            switch (a.a[cVar.ordinal()]) {
                case 1:
                    sparseArray.put(cVar.getValue(), x.class);
                    break;
                case 2:
                    sparseArray.put(cVar.getValue(), x.class);
                    break;
                case 3:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 4:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 5:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 6:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 7:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 8:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 9:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 10:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 15:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 16:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 17:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 18:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 19:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 20:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 21:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 22:
                    sparseArray.put(cVar.getValue(), o.class);
                    break;
                case 23:
                    sparseArray.put(cVar.getValue(), z.class);
                    break;
                case 24:
                    sparseArray.put(cVar.getValue(), com.kakao.talk.db.model.chatlog.e.class);
                    break;
                case 25:
                    sparseArray.put(cVar.getValue(), C1900b.class);
                    break;
                case 26:
                    sparseArray.put(cVar.getValue(), com.kakao.talk.db.model.chatlog.f.class);
                    break;
                case 27:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 28:
                    sparseArray.put(cVar.getValue(), com.kakao.talk.db.model.chatlog.i.class);
                    break;
                case 29:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 30:
                    sparseArray.put(cVar.getValue(), com.kakao.talk.db.model.chatlog.f.class);
                    break;
                case 31:
                    sparseArray.put(cVar.getValue(), com.kakao.talk.db.model.chatlog.f.class);
                    break;
                case 32:
                    sparseArray.put(cVar.getValue(), u.class);
                    break;
                case 33:
                    sparseArray.put(cVar.getValue(), A.class);
                    break;
                case 34:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 35:
                    sparseArray.put(cVar.getValue(), com.kakao.talk.db.model.chatlog.j.class);
                    break;
                case 36:
                    sparseArray.put(cVar.getValue(), s.class);
                    break;
                case 37:
                    sparseArray.put(cVar.getValue(), com.kakao.talk.db.model.chatlog.g.class);
                    break;
                case 38:
                    sparseArray.put(cVar.getValue(), com.kakao.talk.db.model.chatlog.f.class);
                    break;
                case 39:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 40:
                    sparseArray.put(cVar.getValue(), com.kakao.talk.db.model.chatlog.f.class);
                    break;
                case 41:
                    sparseArray.put(cVar.getValue(), v.class);
                    break;
                case 42:
                    sparseArray.put(cVar.getValue(), r.class);
                    break;
                case 43:
                    sparseArray.put(cVar.getValue(), com.kakao.talk.db.model.chatlog.f.class);
                    break;
                case 44:
                    sparseArray.put(cVar.getValue(), t.class);
                    break;
                case 45:
                    sparseArray.put(cVar.getValue(), m.class);
                    break;
                case 46:
                    sparseArray.put(cVar.getValue(), n.class);
                    break;
                case 47:
                    sparseArray.put(cVar.getValue(), B.class);
                    break;
                case 48:
                    sparseArray.put(cVar.getValue(), com.kakao.talk.db.model.chatlog.h.class);
                    break;
                case 49:
                    sparseArray.put(cVar.getValue(), C1899a.class);
                    break;
                case 50:
                    sparseArray.put(cVar.getValue(), q.class);
                    break;
                case 51:
                    sparseArray.put(cVar.getValue(), p.class);
                    break;
                case 52:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 53:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 54:
                    sparseArray.put(cVar.getValue(), u.class);
                    break;
                case 55:
                    sparseArray.put(cVar.getValue(), A.class);
                    break;
                case 56:
                    sparseArray.put(cVar.getValue(), r.class);
                    break;
                case 57:
                    sparseArray.put(cVar.getValue(), y.class);
                    break;
                case 58:
                    sparseArray.put(cVar.getValue(), y.class);
                    break;
                case 59:
                    sparseArray.put(cVar.getValue(), w.class);
                    break;
                case 60:
                    sparseArray.put(cVar.getValue(), com.kakao.talk.db.model.chatlog.k.class);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        a = sparseArray;
    }

    public static final Class<? extends com.kakao.talk.db.model.chatlog.c> a(Op.c cVar) {
        Intrinsics.j(cVar, "<this>");
        Class<? extends com.kakao.talk.db.model.chatlog.c> cls = a.get(cVar.getValue());
        Intrinsics.i(cls, "get(...)");
        return cls;
    }

    public static final Op.c b(Op.c cVar) {
        Intrinsics.j(cVar, "<this>");
        return a.a[cVar.ordinal()] == 45 ? Op.c.Photo : cVar;
    }

    public static final boolean c(Op.c cVar) {
        Intrinsics.j(cVar, "<this>");
        return EnumSet.of(Op.c.AnimatedEmoticon, Op.c.AnimatedSticker, Op.c.AnimatedStickerEx, Op.c.Sticker, Op.c.Spritecon).contains(cVar);
    }

    public static final boolean d(Op.c cVar) {
        Intrinsics.j(cVar, "<this>");
        return EnumSet.of(Op.c.Feed, Op.c.TimeLine, Op.c.LastRead, Op.c.SpamFeed, Op.c.LostChatLogsFeed, Op.c.SecretChatWelcomeFeed, Op.c.SecretChatInSecureFeed, Op.c.PNCFeed, Op.c.AlimtalkSpamFeed, Op.c.ChannelAuthenticationNoticeFeed, Op.c.ECommerceNoticeFeed, Op.c.ChatLogStoreNoticeFeed, Op.c.OpenLinkV1SeparatorFeed, Op.c.OpenChatMarketWelcomeFeed).contains(cVar);
    }

    public static final boolean e(Op.c cVar) {
        Intrinsics.j(cVar, "<this>");
        return EnumSet.of(Op.c.Photo, Op.c.Video, Op.c.MultiPhoto, Op.c.File).contains(cVar);
    }

    public static final boolean f(Op.c cVar) {
        Intrinsics.j(cVar, "<this>");
        return cVar == Op.c.MultiPhoto;
    }

    public static final boolean g(Op.c cVar) {
        Intrinsics.j(cVar, "<this>");
        return cVar == Op.c.Photo || cVar == Op.c.MultiPhoto;
    }

    public static final boolean h(Op.c cVar) {
        Intrinsics.j(cVar, "<this>");
        return EnumSet.of(Op.c.Text, Op.c.Photo, Op.c.Video, Op.c.Contact, Op.c.Audio, Op.c.AnimatedEmoticon, Op.c.Link, Op.c.Avatar, Op.c.Sticker, Op.c.Schedule, Op.c.Vote, Op.c.Location, Op.c.Profile, Op.c.File, Op.c.AnimatedSticker, Op.c.Spritecon, Op.c.SharpSearch, Op.c.Post, Op.c.AnimatedStickerEx, Op.c.Reply, Op.c.MultiPhoto, Op.c.Mvoip, Op.c.VoxRoom, Op.c.Leverage, Op.c.ScheduleForOpenLink, Op.c.VoteForOpenLink, Op.c.PostForOpenLink, Op.c.Universal).contains(cVar);
    }

    public static final boolean i(Op.c cVar, Uri uri) {
        Intrinsics.j(cVar, "<this>");
        int i = a.a[cVar.ordinal()];
        if (i != 25 && i != 37 && i != 45) {
            switch (i) {
                case 21:
                    return l(cVar, uri) == v.a.LongMessage;
                case 22:
                case 23:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    public static final boolean j(Op.c cVar) {
        Intrinsics.j(cVar, "<this>");
        return EnumSet.of(Op.c.Photo, Op.c.Video, Op.c.MultiPhoto).contains(cVar);
    }

    public static final boolean k(Op.c cVar) {
        Intrinsics.j(cVar, "<this>");
        return EnumSet.of(Op.c.AnimatedEmoticon, Op.c.AnimatedSticker, Op.c.AnimatedStickerEx, Op.c.Sticker, Op.c.Spritecon, Op.c.Text, Op.c.Reply).contains(cVar);
    }

    public static final v.a l(Op.c cVar, Uri uri) {
        Intrinsics.j(cVar, "<this>");
        int i = a.a[cVar.ordinal()];
        if (i == 28) {
            return v.a.App2App;
        }
        if (i == 40) {
            return v.a.Spritecon;
        }
        if (i != 43) {
            if (i != 45) {
                if (i != 54) {
                    if (i != 55) {
                        switch (i) {
                            case 21:
                                return uri == null ? v.a.Undefined : v.a.LongMessage;
                            case 22:
                                break;
                            case 23:
                                return v.a.Video;
                            case 24:
                                return v.a.Contact;
                            case 25:
                                return v.a.Audio;
                            case 26:
                                return v.a.AnimatedEmoticon;
                            default:
                                switch (i) {
                                    case 30:
                                        return v.a.Avatar;
                                    case 31:
                                        return v.a.Sticker;
                                    case 32:
                                        break;
                                    case 33:
                                        break;
                                    default:
                                        switch (i) {
                                            case 35:
                                                return v.a.Location;
                                            case 36:
                                                return v.a.Profile;
                                            case 37:
                                                return v.a.File;
                                            case 38:
                                                break;
                                            default:
                                                return null;
                                        }
                                        break;
                                }
                                break;
                        }
                    }
                    return v.a.Vote;
                }
                return v.a.Schedule;
            }
            return v.a.Image;
        }
        return v.a.AnimatedSticker;
    }
}
