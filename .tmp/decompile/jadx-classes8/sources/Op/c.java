package Op;

import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ChatMessageType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\bH\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bK¨\u0006L"}, d2 = {"LOp/c;", "", "", "value", "", "mimeType", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "getValue", "()I", "Ljava/lang/String;", "getMimeType", "()Ljava/lang/String;", "Companion", "a", "UNDEFINED", "Category", "OpenChatMarketWelcomeFeed", "OpenChatMarketWelcomeMessage", "PartnerECommerceNoticeFeed", "PartnerStoreNoticeFeed", "ChannelAuthenticationNoticeFeed", "OpenLinkV1SeparatorFeed", "ChatLogStoreNoticeFeed", "ECommerceNoticeFeed", "OpenLinkIllegalBlind", "DeletedAll", "AlimtalkSpamFeed", "PNCFeed", "SecretChatInSecureFeed", "SecretChatWelcomeFeed", "LostChatLogsFeed", "SpamFeed", "LastRead", "KakaoLink", "TimeLine", "Feed", "Text", "Photo", "Video", "Contact", "Audio", "AnimatedEmoticon", "DigitalItemGift", "Link", "OldLocation", "Avatar", "Sticker", "Schedule", "Vote", "CJ20121212", "Location", "Profile", "File", "AnimatedSticker", "Nudge", "Spritecon", "SharpSearch", "Post", "AnimatedStickerEx", "Reply", "MultiPhoto", "Mvoip", "VoxRoom", "Leverage", "Alimtalk", "PlusLeverage", "Plus", "PlusEvent", "PlusViral", "ScheduleForOpenLink", "VoteForOpenLink", "PostForOpenLink", "Universal", "UniversalAlimtalk", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final int DELETED_ALL_CHAT_TYPE = 16384;
    public static final int OPENLINK_ILLEGAL_BLIND = 32768;
    public static final int SECRET_CHAT_TYPE = 268435456;
    private final String mimeType;
    private final int value;
    public static final c UNDEFINED = new c("UNDEFINED", 0, -999999, "undefined/*");
    public static final c Category = new c("Category", 1, -100, "undefined/*");
    public static final c OpenChatMarketWelcomeFeed = new c("OpenChatMarketWelcomeFeed", 2, -21, "undefined/*");
    public static final c OpenChatMarketWelcomeMessage = new c("OpenChatMarketWelcomeMessage", 3, -20, "text/plain");
    public static final c PartnerECommerceNoticeFeed = new c("PartnerECommerceNoticeFeed", 4, -19, "undefined/*");
    public static final c PartnerStoreNoticeFeed = new c("PartnerStoreNoticeFeed", 5, -18, "undefined/*");
    public static final c ChannelAuthenticationNoticeFeed = new c("ChannelAuthenticationNoticeFeed", 6, -17, "undefined/*");
    public static final c OpenLinkV1SeparatorFeed = new c("OpenLinkV1SeparatorFeed", 7, -16, "undefined/*");
    public static final c ChatLogStoreNoticeFeed = new c("ChatLogStoreNoticeFeed", 8, -15, "undefined/*");
    public static final c ECommerceNoticeFeed = new c("ECommerceNoticeFeed", 9, -14, "undefined/*");
    public static final c OpenLinkIllegalBlind = new c("OpenLinkIllegalBlind", 10, -13, "undefined/*");
    public static final c DeletedAll = new c("DeletedAll", 11, -11, "undefined/*");
    public static final c AlimtalkSpamFeed = new c("AlimtalkSpamFeed", 12, -10, "undefined/*");
    public static final c PNCFeed = new c("PNCFeed", 13, -9, "undefined/*");
    public static final c SecretChatInSecureFeed = new c("SecretChatInSecureFeed", 14, -7, "undefined/*");
    public static final c SecretChatWelcomeFeed = new c("SecretChatWelcomeFeed", 15, -6, "undefined/*");
    public static final c LostChatLogsFeed = new c("LostChatLogsFeed", 16, -5, "undefined/*");
    public static final c SpamFeed = new c("SpamFeed", 17, -4, "undefined/*");
    public static final c LastRead = new c("LastRead", 18, -3, "undefined/*");

    @Deprecated
    public static final c KakaoLink = new c("KakaoLink", 19, -2, "text/plain");
    public static final c TimeLine = new c("TimeLine", 20, -1, "undefined/*");
    public static final c Feed = new c("Feed", 21, 0, "undefined/*");
    public static final c Text = new c("Text", 22, 1, "text/plain");
    public static final c Photo = new c("Photo", 23, 2, "image/*");
    public static final c Video = new c("Video", 24, 3, "video/*");
    public static final c Contact = new c("Contact", 25, 4, "text/x-vcard");
    public static final c Audio = new c("Audio", 26, 5, "audio/*");
    public static final c AnimatedEmoticon = new c("AnimatedEmoticon", 27, 6, "text/plain");

    @Deprecated
    public static final c DigitalItemGift = new c("DigitalItemGift", 28, 7, "text/plain");
    public static final c Link = new c("Link", 29, 9, "text/plain");

    @Deprecated
    public static final c OldLocation = new c("OldLocation", 30, 10, "text/location");

    @Deprecated
    public static final c Avatar = new c("Avatar", 31, 11, "text/plain");
    public static final c Sticker = new c("Sticker", 32, 12, "text/plain");
    public static final c Schedule = new c("Schedule", 33, 13, "text/plain");
    public static final c Vote = new c("Vote", 34, 14, "text/plain");

    @Deprecated
    public static final c CJ20121212 = new c("CJ20121212", 35, 15, "text/plain");
    public static final c Location = new c("Location", 36, 16, "text/location");
    public static final c Profile = new c("Profile", 37, 17, "text/profile");
    public static final c File = new c("File", 38, 18, "application/*");
    public static final c AnimatedSticker = new c("AnimatedSticker", 39, 20, "text/plain");

    @Deprecated
    public static final c Nudge = new c("Nudge", 40, 21, "text/plain");
    public static final c Spritecon = new c("Spritecon", 41, 22, "text/plain");
    public static final c SharpSearch = new c("SharpSearch", 42, 23, "text/search");
    public static final c Post = new c("Post", 43, 24, "text/plain");
    public static final c AnimatedStickerEx = new c("AnimatedStickerEx", 44, 25, "text/plain");
    public static final c Reply = new c("Reply", 45, 26, "text/plain");
    public static final c MultiPhoto = new c("MultiPhoto", 46, 27, "image/*");
    public static final c Mvoip = new c("Mvoip", 47, 51, "text/plain");
    public static final c VoxRoom = new c("VoxRoom", 48, 52, "text/plain");
    public static final c Leverage = new c("Leverage", 49, 71, "text/leverage");
    public static final c Alimtalk = new c("Alimtalk", 50, 72, "text/plain");
    public static final c PlusLeverage = new c("PlusLeverage", 51, 73, "text/leverage");

    @Deprecated
    public static final c Plus = new c("Plus", 52, 81, "text/plain");

    @Deprecated
    public static final c PlusEvent = new c("PlusEvent", 53, 82, "text/plain");

    @Deprecated
    public static final c PlusViral = new c("PlusViral", 54, 83, "text/plain");
    public static final c ScheduleForOpenLink = new c("ScheduleForOpenLink", 55, 96, "text/plain");
    public static final c VoteForOpenLink = new c("VoteForOpenLink", 56, 97, "text/plain");
    public static final c PostForOpenLink = new c("PostForOpenLink", 57, 98, "text/plain");
    public static final c Universal = new c("Universal", 58, 100, "text/plain");
    public static final c UniversalAlimtalk = new c("UniversalAlimtalk", 59, 101, "text/plain");

    /* JADX INFO: renamed from: Op.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatMessageType.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"LOp/c$a;", "", "<init>", "()V", "", "type", "", "e", "(I)Z", "f", "g", "i", "h", "d", "(I)I", "c", "a", "value", "LOp/c;", "b", "(I)LOp/c;", "SECRET_CHAT_TYPE", "I", "DELETED_ALL_CHAT_TYPE", "OPENLINK_ILLEGAL_BLIND", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(int type) {
            return (-268435457) & type;
        }

        public final c b(int value) {
            Object next;
            c cVar;
            if (e(value)) {
                cVar = c.DeletedAll;
            } else if (g(value)) {
                cVar = c.OpenLinkIllegalBlind;
            } else {
                Iterator it = c.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((c) next).getValue() == value) {
                        break;
                    }
                }
                cVar = (c) next;
            }
            return cVar == null ? c.UNDEFINED : cVar;
        }

        public final int c(int type) {
            return e(type) ? type & (-16385) : i(type) ? (-268435457) & type : type;
        }

        public final int d(int type) {
            return type == c.MultiPhoto.getValue() ? c.Photo.getValue() : type;
        }

        public final boolean e(int type) {
            return type > 0 && (type & c.DELETED_ALL_CHAT_TYPE) != 0;
        }

        public final boolean f(int type) {
            return e(type) && c(type) == c.Mvoip.getValue();
        }

        public final boolean g(int type) {
            return type > 0 && (32768 & type) != 0;
        }

        public final boolean h(int type) {
            return type == c.Contact.getValue() || type == c.Audio.getValue();
        }

        public final boolean i(int type) {
            return type > 0 && (268435456 & type) != 0;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ c[] $values() {
        return new c[]{UNDEFINED, Category, OpenChatMarketWelcomeFeed, OpenChatMarketWelcomeMessage, PartnerECommerceNoticeFeed, PartnerStoreNoticeFeed, ChannelAuthenticationNoticeFeed, OpenLinkV1SeparatorFeed, ChatLogStoreNoticeFeed, ECommerceNoticeFeed, OpenLinkIllegalBlind, DeletedAll, AlimtalkSpamFeed, PNCFeed, SecretChatInSecureFeed, SecretChatWelcomeFeed, LostChatLogsFeed, SpamFeed, LastRead, KakaoLink, TimeLine, Feed, Text, Photo, Video, Contact, Audio, AnimatedEmoticon, DigitalItemGift, Link, OldLocation, Avatar, Sticker, Schedule, Vote, CJ20121212, Location, Profile, File, AnimatedSticker, Nudge, Spritecon, SharpSearch, Post, AnimatedStickerEx, Reply, MultiPhoto, Mvoip, VoxRoom, Leverage, Alimtalk, PlusLeverage, Plus, PlusEvent, PlusViral, ScheduleForOpenLink, VoteForOpenLink, PostForOpenLink, Universal, UniversalAlimtalk};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = EnumEntriesKt.a(cVarArr$values);
        INSTANCE = new Companion(null);
    }

    private c(String str, int i, int i2, String str2) {
        this.value = i2;
        this.mimeType = str2;
    }

    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final int getValue() {
        return this.value;
    }
}
