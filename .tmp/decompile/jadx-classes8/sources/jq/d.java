package jq;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LocoMethod.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b}\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0003\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~¨\u0006\u007f"}, d2 = {"Ljq/d;", "", "", "isPush", "<init>", "(Ljava/lang/String;IZ)V", "Z", "()Z", "NONE", "GETCONF", "CHECKIN", "BUYCS", "MINI", "DOWN", "SHORT", "POST", "SPOST", "MPOST", "MSG", "COMPLETE", "ADDMEM", "SADDMEM", "CHATINFO", "CHATONROOM", "LOGINLIST", "LCHATLIST", "SETST", "CREATELINK", "JOINLINK", "UPDATELINK", "DELETELINK", "INFOLINK", "SYNCLINK", "UPLINKPROF", "KICKLEAVE", "SYNCMAINPF", "JOININFO", "CHECKJOIN", "BLIND", "SYNCBLIND", "REPORTLINK", "KLDELITEM", "KICKMEM", "REPORTMEM", "SETMEMTYPE", "REACT", "REACTCNT", "RELAYEVENT", "REWRITES", "PING", "CREATE", "PCREATE", "CHATOFF", "SCREATE", "GETPK", "SETPK", "GETLPK", "GETSK", "SETSK", "SWRITE", "SHIP", "MSHIP", "GETTRAILER", "MCHKTOKENS", "LEFT", "GETMETA", "SETMETA", "GETMETAS", "GETMCMETA", "SETMCMETA", "GETCHATST", "SETCHATST", "CHGMETA", "CHGCHATST", "CHANGESVR", "GETMEM", "MEMBER", "MEMLIST", "DELETEMSG", "GETMSGS", "PFINDCHAT", "VOEVENT", "CHGMOMETAS", "GETMOMETA", "BLSYNC", "BLADDITEM", "BLDELITEM", "BLSPAMS", "BLMEMBER", "GETTOKEN", "ACTION", "SYNCACTION", "DECUNREAD", "SYNCCREATE", "INVOICE", "MINVOICE", "SYNCEVENT", "FEED", "DELMEM", "SYNCMODMSG", "RESTART", "LEAVE", "NEWMEM", "SYNCDLMSG", "SYNCMEMT", "SYNCSAFEBT", "SYNCREWR", "KICKED", "KICKOUT", "CHGMCMETA", "CHGLOGMETA", "SYNCJOIN", "LNKDELETED", "WRITE", "FORWARD", "SYNCLINKCR", "SYNCLINKUP", "SYNCLINKDL", "LNKUPDATED", "SYNCLINKPF", "NOTIRCVS", "MCHATLOGS", "SYNCMSG", "UPDATECHAT", "MODIFYMSG", "CLEARNOTI", "SPUSH", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d ACTION;
    public static final d BLADDITEM;
    public static final d BLIND;
    public static final d CHATINFO;
    public static final d CLEARNOTI;
    public static final d FORWARD;
    public static final d GETMETAS;
    public static final d GETMOMETA;
    public static final d LEAVE;
    public static final d MCHATLOGS;
    public static final d MCHKTOKENS;
    public static final d PFINDCHAT;
    public static final d REACTCNT;
    public static final d SCREATE;
    public static final d SETCHATST;
    public static final d SETMEMTYPE;
    public static final d SETST;
    public static final d SHIP;
    public static final d SHORT;
    public static final d UPLINKPROF;
    public static final d WRITE;
    private final boolean isPush;
    public static final d NONE = new d("NONE", 0, false, 1, null);
    public static final d GETCONF = new d("GETCONF", 1, false, 1, null);
    public static final d CHECKIN = new d("CHECKIN", 2, false, 1, null);
    public static final d BUYCS = new d("BUYCS", 3, false, 1, null);
    public static final d MINI = new d("MINI", 4, false, 1, null);
    public static final d DOWN = new d("DOWN", 5, false, 1, null);
    public static final d POST = new d("POST", 7, false, 1, null);
    public static final d SPOST = new d("SPOST", 8, false, 1, null);
    public static final d MPOST = new d("MPOST", 9, false, 1, null);
    public static final d MSG = new d("MSG", 10, true);
    public static final d COMPLETE = new d("COMPLETE", 11, true);
    public static final d ADDMEM = new d("ADDMEM", 12, false, 1, null);
    public static final d SADDMEM = new d("SADDMEM", 13, false, 1, null);
    public static final d CHATONROOM = new d("CHATONROOM", 15, false, 1, null);
    public static final d LOGINLIST = new d("LOGINLIST", 16, false, 1, null);
    public static final d LCHATLIST = new d("LCHATLIST", 17, false, 1, null);
    public static final d CREATELINK = new d("CREATELINK", 19, false, 1, null);
    public static final d JOINLINK = new d("JOINLINK", 20, false, 1, null);
    public static final d UPDATELINK = new d("UPDATELINK", 21, false, 1, null);
    public static final d DELETELINK = new d("DELETELINK", 22, false, 1, null);
    public static final d INFOLINK = new d("INFOLINK", 23, false, 1, null);
    public static final d SYNCLINK = new d("SYNCLINK", 24, false, 1, null);
    public static final d KICKLEAVE = new d("KICKLEAVE", 26, false, 1, null);
    public static final d SYNCMAINPF = new d("SYNCMAINPF", 27, false, 1, null);
    public static final d JOININFO = new d("JOININFO", 28, false, 1, null);
    public static final d CHECKJOIN = new d("CHECKJOIN", 29, false, 1, null);
    public static final d SYNCBLIND = new d("SYNCBLIND", 31, true);
    public static final d REPORTLINK = new d("REPORTLINK", 32, false, 1, null);
    public static final d KLDELITEM = new d("KLDELITEM", 33, false, 1, null);
    public static final d KICKMEM = new d("KICKMEM", 34, false, 1, null);
    public static final d REPORTMEM = new d("REPORTMEM", 35, false, 1, null);
    public static final d REACT = new d("REACT", 37, false, 1, null);
    public static final d RELAYEVENT = new d("RELAYEVENT", 39, false, 1, null);
    public static final d REWRITES = new d("REWRITES", 40, false, 1, null);
    public static final d PING = new d("PING", 41, false, 1, null);
    public static final d CREATE = new d("CREATE", 42, false, 1, null);
    public static final d PCREATE = new d("PCREATE", 43, false, 1, null);
    public static final d CHATOFF = new d("CHATOFF", 44, false, 1, null);
    public static final d GETPK = new d("GETPK", 46, false, 1, null);
    public static final d SETPK = new d("SETPK", 47, false, 1, null);
    public static final d GETLPK = new d("GETLPK", 48, false, 1, null);
    public static final d GETSK = new d("GETSK", 49, false, 1, null);
    public static final d SETSK = new d("SETSK", 50, false, 1, null);
    public static final d SWRITE = new d("SWRITE", 51, false, 1, null);
    public static final d MSHIP = new d("MSHIP", 53, false, 1, null);
    public static final d GETTRAILER = new d("GETTRAILER", 54, false, 1, null);
    public static final d LEFT = new d("LEFT", 56, true);
    public static final d GETMETA = new d("GETMETA", 57, false, 1, null);
    public static final d SETMETA = new d("SETMETA", 58, false, 1, null);
    public static final d GETMCMETA = new d("GETMCMETA", 60, false, 1, null);
    public static final d SETMCMETA = new d("SETMCMETA", 61, false, 1, null);
    public static final d GETCHATST = new d("GETCHATST", 62, false, 1, null);
    public static final d CHGMETA = new d("CHGMETA", 64, true);
    public static final d CHGCHATST = new d("CHGCHATST", 65, true);
    public static final d CHANGESVR = new d("CHANGESVR", 66, true);
    public static final d GETMEM = new d("GETMEM", 67, false, 1, null);
    public static final d MEMBER = new d("MEMBER", 68, false, 1, null);
    public static final d MEMLIST = new d("MEMLIST", 69, false, 1, null);
    public static final d DELETEMSG = new d("DELETEMSG", 70, false, 1, null);
    public static final d GETMSGS = new d("GETMSGS", 71, false, 1, null);
    public static final d VOEVENT = new d("VOEVENT", 73, true);
    public static final d CHGMOMETAS = new d("CHGMOMETAS", 74, true);
    public static final d BLSYNC = new d("BLSYNC", 76, true);
    public static final d BLDELITEM = new d("BLDELITEM", 78, false, 1, null);
    public static final d BLSPAMS = new d("BLSPAMS", 79, false, 1, null);
    public static final d BLMEMBER = new d("BLMEMBER", 80, false, 1, null);
    public static final d GETTOKEN = new d("GETTOKEN", 81, false, 1, null);
    public static final d SYNCACTION = new d("SYNCACTION", 83, true);
    public static final d DECUNREAD = new d("DECUNREAD", 84, true);
    public static final d SYNCCREATE = new d("SYNCCREATE", 85, true);
    public static final d INVOICE = new d("INVOICE", 86, true);
    public static final d MINVOICE = new d("MINVOICE", 87, true);
    public static final d SYNCEVENT = new d("SYNCEVENT", 88, true);
    public static final d FEED = new d("FEED", 89, true);
    public static final d DELMEM = new d("DELMEM", 90, true);
    public static final d SYNCMODMSG = new d("SYNCMODMSG", 91, true);
    public static final d RESTART = new d("RESTART", 92, true);
    public static final d NEWMEM = new d("NEWMEM", 94, true);
    public static final d SYNCDLMSG = new d("SYNCDLMSG", 95, true);
    public static final d SYNCMEMT = new d("SYNCMEMT", 96, true);
    public static final d SYNCSAFEBT = new d("SYNCSAFEBT", 97, true);
    public static final d SYNCREWR = new d("SYNCREWR", 98, true);
    public static final d KICKED = new d("KICKED", 99, true);
    public static final d KICKOUT = new d("KICKOUT", 100, true);
    public static final d CHGMCMETA = new d("CHGMCMETA", 101, true);
    public static final d CHGLOGMETA = new d("CHGLOGMETA", 102, true);
    public static final d SYNCJOIN = new d("SYNCJOIN", 103, true);
    public static final d LNKDELETED = new d("LNKDELETED", 104, true);
    public static final d SYNCLINKCR = new d("SYNCLINKCR", 107, true);
    public static final d SYNCLINKUP = new d("SYNCLINKUP", 108, true);
    public static final d SYNCLINKDL = new d("SYNCLINKDL", 109, true);
    public static final d LNKUPDATED = new d("LNKUPDATED", 110, true);
    public static final d SYNCLINKPF = new d("SYNCLINKPF", 111, true);
    public static final d NOTIRCVS = new d("NOTIRCVS", 112, false, 1, null);
    public static final d SYNCMSG = new d("SYNCMSG", 114, false, 1, null);
    public static final d UPDATECHAT = new d("UPDATECHAT", 115, false, 1, null);
    public static final d MODIFYMSG = new d("MODIFYMSG", 116, false, 1, null);
    public static final d SPUSH = new d("SPUSH", 118, true);

    private static final /* synthetic */ d[] $values() {
        return new d[]{NONE, GETCONF, CHECKIN, BUYCS, MINI, DOWN, SHORT, POST, SPOST, MPOST, MSG, COMPLETE, ADDMEM, SADDMEM, CHATINFO, CHATONROOM, LOGINLIST, LCHATLIST, SETST, CREATELINK, JOINLINK, UPDATELINK, DELETELINK, INFOLINK, SYNCLINK, UPLINKPROF, KICKLEAVE, SYNCMAINPF, JOININFO, CHECKJOIN, BLIND, SYNCBLIND, REPORTLINK, KLDELITEM, KICKMEM, REPORTMEM, SETMEMTYPE, REACT, REACTCNT, RELAYEVENT, REWRITES, PING, CREATE, PCREATE, CHATOFF, SCREATE, GETPK, SETPK, GETLPK, GETSK, SETSK, SWRITE, SHIP, MSHIP, GETTRAILER, MCHKTOKENS, LEFT, GETMETA, SETMETA, GETMETAS, GETMCMETA, SETMCMETA, GETCHATST, SETCHATST, CHGMETA, CHGCHATST, CHANGESVR, GETMEM, MEMBER, MEMLIST, DELETEMSG, GETMSGS, PFINDCHAT, VOEVENT, CHGMOMETAS, GETMOMETA, BLSYNC, BLADDITEM, BLDELITEM, BLSPAMS, BLMEMBER, GETTOKEN, ACTION, SYNCACTION, DECUNREAD, SYNCCREATE, INVOICE, MINVOICE, SYNCEVENT, FEED, DELMEM, SYNCMODMSG, RESTART, LEAVE, NEWMEM, SYNCDLMSG, SYNCMEMT, SYNCSAFEBT, SYNCREWR, KICKED, KICKOUT, CHGMCMETA, CHGLOGMETA, SYNCJOIN, LNKDELETED, WRITE, FORWARD, SYNCLINKCR, SYNCLINKUP, SYNCLINKDL, LNKUPDATED, SYNCLINKPF, NOTIRCVS, MCHATLOGS, SYNCMSG, UPDATECHAT, MODIFYMSG, CLEARNOTI, SPUSH};
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        SHORT = new d("SHORT", 6, false, 1, defaultConstructorMarker);
        CHATINFO = new d("CHATINFO", 14, false, 1, defaultConstructorMarker);
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        SETST = new d("SETST", 18, false, 1, defaultConstructorMarker2);
        UPLINKPROF = new d("UPLINKPROF", 25, false, 1, defaultConstructorMarker2);
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        BLIND = new d("BLIND", 30, false, 1, defaultConstructorMarker3);
        SETMEMTYPE = new d("SETMEMTYPE", 36, false, 1, defaultConstructorMarker3);
        REACTCNT = new d("REACTCNT", 38, false, 1, defaultConstructorMarker2);
        SCREATE = new d("SCREATE", 45, false, 1, defaultConstructorMarker2);
        SHIP = new d("SHIP", 52, false, 1, defaultConstructorMarker2);
        DefaultConstructorMarker defaultConstructorMarker4 = null;
        MCHKTOKENS = new d("MCHKTOKENS", 55, false, 1, defaultConstructorMarker4);
        GETMETAS = new d("GETMETAS", 59, false, 1, defaultConstructorMarker4);
        SETCHATST = new d("SETCHATST", 63, false, 1, defaultConstructorMarker2);
        DefaultConstructorMarker defaultConstructorMarker5 = null;
        PFINDCHAT = new d("PFINDCHAT", 72, false, 1, defaultConstructorMarker5);
        int i = 1;
        DefaultConstructorMarker defaultConstructorMarker6 = null;
        boolean z = false;
        GETMOMETA = new d("GETMOMETA", 75, z, i, defaultConstructorMarker6);
        BLADDITEM = new d("BLADDITEM", 77, z, i, defaultConstructorMarker6);
        ACTION = new d("ACTION", 82, false, 1, defaultConstructorMarker5);
        int i2 = 1;
        DefaultConstructorMarker defaultConstructorMarker7 = null;
        boolean z2 = false;
        LEAVE = new d("LEAVE", 93, z2, i2, defaultConstructorMarker7);
        WRITE = new d("WRITE", 105, z2, i2, defaultConstructorMarker7);
        DefaultConstructorMarker defaultConstructorMarker8 = null;
        FORWARD = new d("FORWARD", 106, false, 1, defaultConstructorMarker8);
        MCHATLOGS = new d("MCHATLOGS", 113, false, 1, defaultConstructorMarker8);
        CLEARNOTI = new d("CLEARNOTI", 117, false, 1, defaultConstructorMarker5);
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = EnumEntriesKt.a(dVarArr$values);
    }

    private d(String str, int i, boolean z) {
        this.isPush = z;
    }

    public static EnumEntries<d> getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: isPush, reason: from getter */
    public final boolean getIsPush() {
        return this.isPush;
    }

    public /* synthetic */ d(String str, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 1) != 0 ? false : z);
    }
}
