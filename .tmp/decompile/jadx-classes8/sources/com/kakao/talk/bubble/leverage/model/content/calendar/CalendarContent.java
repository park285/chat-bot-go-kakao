package com.kakao.talk.bubble.leverage.model.content.calendar;

import Bn.q;
import IZ.C;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.leverage.model.component.Button;
import com.kakao.talk.bubble.leverage.model.component.ButtonListItem;
import com.kakao.talk.bubble.leverage.model.component.ButtonType;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.content.calendar.CalendarButtonListItem;
import com.kakao.talk.bubble.leverage.model.content.calendar.CalendarLocation;
import com.kakao.talk.bubble.leverage.model.content.calendar.CalendarUser;
import com.kakao.talk.db.model.Friend;
import cr.C1912a;
import iq.EnumC2825b;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p50.c;
import yM.t;

/* JADX INFO: compiled from: CalendarContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bL\b\u0087\b\u0018\u0000 \u008a\u00012\u00020\u0001:\u0003\u008a\u0001MB¿\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019Bµ\u0001\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0014\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0018\u0010\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010#J\u0017\u0010%\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b*\u0010+J!\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020\u00162\b\u0010-\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b/\u00100J!\u00103\u001a\u00020\u00022\u0006\u00101\u001a\u00020&2\b\u00102\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b3\u00104J'\u0010;\u001a\u00020:2\u0006\u00105\u001a\u00020\u00002\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0001¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\f¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u0002¢\u0006\u0004\bC\u0010\u001fJ\u0015\u0010E\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\f¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bG\u0010\u001fJ\u0010\u0010H\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bH\u0010IJ\u001a\u0010K\u001a\u00020\f2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bK\u0010LR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bM\u0010N\u0012\u0004\bR\u0010S\u001a\u0004\bO\u0010\u001f\"\u0004\bP\u0010QR(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bA\u0010T\u0012\u0004\bX\u0010S\u001a\u0004\bU\u0010I\"\u0004\bV\u0010WR(\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bY\u0010T\u0012\u0004\b\\\u0010S\u001a\u0004\bZ\u0010I\"\u0004\b[\u0010WR*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b/\u0010N\u0012\u0004\b_\u0010S\u001a\u0004\b]\u0010\u001f\"\u0004\b^\u0010QR*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u0010N\u0012\u0004\bb\u0010S\u001a\u0004\b`\u0010\u001f\"\u0004\ba\u0010QR*\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010c\u0012\u0004\bh\u0010S\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR*\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bi\u0010N\u0012\u0004\bl\u0010S\u001a\u0004\bj\u0010\u001f\"\u0004\bk\u0010QR(\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b3\u0010m\u0012\u0004\bq\u0010S\u001a\u0004\bn\u0010>\"\u0004\bo\u0010pR*\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010N\u0012\u0004\bt\u0010S\u001a\u0004\br\u0010\u001f\"\u0004\bs\u0010QR*\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bE\u0010N\u0012\u0004\bv\u0010S\u001a\u0004\bi\u0010\u001f\"\u0004\bu\u0010QR(\u0010\u0010\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010m\u0012\u0004\bx\u0010S\u001a\u0004\bY\u0010>\"\u0004\bw\u0010pR*\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bC\u0010N\u0012\u0004\b{\u0010S\u001a\u0004\by\u0010\u001f\"\u0004\bz\u0010QR,\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001a\n\u0004\bd\u0010|\u0012\u0005\b\u0081\u0001\u0010S\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R6\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\br\u0010\u0082\u0001\u0012\u0005\b\u0087\u0001\u0010S\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R,\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0016\n\u0005\b`\u0010\u0082\u0001\u0012\u0005\b\u0089\u0001\u0010S\u001a\u0006\b\u0088\u0001\u0010\u0084\u0001¨\u0006\u008b\u0001"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarContent;", "", "", "eId", "", "type", "alarmMin", "icon", "subject", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser;", "ownerUser", "timeZone", "", "lunar", "startAt", "endAt", "allDay", "rrule", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation;", "location", "", "tagMembers", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarButtonListItem;", "buttonList", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation;Ljava/util/List;Ljava/util/List;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "t", "()Ljava/lang/String;", "i", "time", "e", "(Ljava/lang/String;)Ljava/lang/String;", "r", "k", "", "q", "(Ljava/lang/String;)J", "Ljava/time/ZonedDateTime;", "f", "(Ljava/lang/String;)Ljava/time/ZonedDateTime;", "calButtonItem", "text", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "d", "(Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarButtonListItem;Ljava/lang/String;)Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "talkUserId", "userNickName", "h", "(JLjava/lang/String;)Ljava/lang/String;", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "v", "(Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "u", "()Z", "Lcom/kakao/talk/bubble/leverage/model/content/NotiContent;", "notiContent", "b", "(Lcom/kakao/talk/bubble/leverage/model/content/NotiContent;)Lcom/kakao/talk/bubble/leverage/model/content/NotiContent;", "l", "narrative", "j", "(Z)Ljava/lang/String;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEId", "setEId", "(Ljava/lang/String;)V", "getEId$annotations", "()V", "I", "getType", "setType", "(I)V", "getType$annotations", "c", "getAlarmMin", "setAlarmMin", "getAlarmMin$annotations", "getIcon", "setIcon", "getIcon$annotations", "o", "setSubject", "getSubject$annotations", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser;", "m", "()Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser;", "setOwnerUser", "(Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarUser;)V", "getOwnerUser$annotations", "g", "s", "setTimeZone", "getTimeZone$annotations", "Z", "getLunar", "setLunar", "(Z)V", "getLunar$annotations", "n", "setStartAt", "getStartAt$annotations", "setEndAt", "getEndAt$annotations", "setAllDay", "getAllDay$annotations", "getRrule", "setRrule", "getRrule$annotations", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation;", "getLocation", "()Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation;", "setLocation", "(Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarLocation;)V", "getLocation$annotations", "Ljava/util/List;", "p", "()Ljava/util/List;", "setTagMembers", "(Ljava/util/List;)V", "getTagMembers$annotations", "getButtonList", "getButtonList$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class CalendarContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int p = 8;

    @JvmField
    public static final KSerializer<Object>[] q = {null, null, null, null, null, null, null, null, null, null, null, null, null, new f<>(CalendarUser.a.a), new f<>(CalendarButtonListItem.a.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String eId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int alarmMin;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String icon;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String subject;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public CalendarUser ownerUser;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public String timeZone;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public boolean lunar;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String startAt;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public String endAt;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public boolean allDay;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public String rrule;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public CalendarLocation location;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public List<CalendarUser> tagMembers;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final List<CalendarButtonListItem> buttonList;

    /* JADX INFO: compiled from: CalendarContent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarContent$Companion;", "", "<init>", "()V", "TYPE_INVITE", "", "TYPE_CHANGE", "TYPE_CANCEL", "TYPE_ALARM", "TYPE_SHARE", "TYPE_ADD", "TYPE_BIRTHDAY", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CalendarContent> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    public CalendarContent() {
        this((String) null, 0, 0, (String) null, (String) null, (CalendarUser) null, (String) null, false, (String) null, (String) null, false, (String) null, (CalendarLocation) null, (List) null, (List) null, 32767, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void v(CalendarContent self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = q;
        if (output.o(serialDesc, 0) || self.eId != null) {
            output.z(serialDesc, 0, Y0.a, self.eId);
        }
        if (output.o(serialDesc, 1) || self.type != -1) {
            output.l(serialDesc, 1, self.type);
        }
        if (output.o(serialDesc, 2) || self.alarmMin != -1) {
            output.l(serialDesc, 2, self.alarmMin);
        }
        if (output.o(serialDesc, 3) || self.icon != null) {
            output.z(serialDesc, 3, Y0.a, self.icon);
        }
        if (output.o(serialDesc, 4) || self.subject != null) {
            output.z(serialDesc, 4, Y0.a, self.subject);
        }
        if (output.o(serialDesc, 5) || self.ownerUser != null) {
            output.z(serialDesc, 5, CalendarUser.a.a, self.ownerUser);
        }
        if (output.o(serialDesc, 6) || self.timeZone != null) {
            output.z(serialDesc, 6, Y0.a, self.timeZone);
        }
        if (output.o(serialDesc, 7) || self.lunar) {
            output.m(serialDesc, 7, self.lunar);
        }
        if (output.o(serialDesc, 8) || self.startAt != null) {
            output.z(serialDesc, 8, Y0.a, self.startAt);
        }
        if (output.o(serialDesc, 9) || self.endAt != null) {
            output.z(serialDesc, 9, Y0.a, self.endAt);
        }
        if (output.o(serialDesc, 10) || self.allDay) {
            output.m(serialDesc, 10, self.allDay);
        }
        if (output.o(serialDesc, 11) || self.rrule != null) {
            output.z(serialDesc, 11, Y0.a, self.rrule);
        }
        if (output.o(serialDesc, 12) || self.location != null) {
            output.z(serialDesc, 12, CalendarLocation.a.a, self.location);
        }
        if (output.o(serialDesc, 13) || self.tagMembers != null) {
            output.z(serialDesc, 13, pVarArr[13], self.tagMembers);
        }
        if (!output.o(serialDesc, 14) && self.buttonList == null) {
            return;
        }
        output.z(serialDesc, 14, pVarArr[14], self.buttonList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.log.noncrash.OmittedAttachmentException */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0388  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.kakao.talk.bubble.leverage.model.content.NotiContent b(com.kakao.talk.bubble.leverage.model.content.NotiContent r24) throws com.kakao.talk.log.noncrash.OmittedAttachmentException {
        /*
            Method dump skipped, instruction units count: 950
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.model.content.calendar.CalendarContent.b(com.kakao.talk.bubble.leverage.model.content.NotiContent):com.kakao.talk.bubble.leverage.model.content.NotiContent");
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getAllDay() {
        return this.allDay;
    }

    public final ButtonListItem d(CalendarButtonListItem calButtonItem, String text) {
        return new ButtonListItem(new Button("both", (ButtonType) null, (Boolean) null, (String) null, text, (String) null, 46, (DefaultConstructorMarker) null), new Link(calButtonItem.getLca(), calButtonItem.getLci(), calButtonItem.getLcp(), calButtonItem.getLcm(), calButtonItem.getLpc(), calButtonItem.getLmo(), (String) null, (String) null, calButtonItem.getLaa(), (String) null, (String) null, (String) null, 3776, (DefaultConstructorMarker) null));
    }

    public final String e(String time) {
        return C1912a.b(f(time));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarContent)) {
            return false;
        }
        CalendarContent calendarContent = (CalendarContent) other;
        return Intrinsics.e(this.eId, calendarContent.eId) && this.type == calendarContent.type && this.alarmMin == calendarContent.alarmMin && Intrinsics.e(this.icon, calendarContent.icon) && Intrinsics.e(this.subject, calendarContent.subject) && Intrinsics.e(this.ownerUser, calendarContent.ownerUser) && Intrinsics.e(this.timeZone, calendarContent.timeZone) && this.lunar == calendarContent.lunar && Intrinsics.e(this.startAt, calendarContent.startAt) && Intrinsics.e(this.endAt, calendarContent.endAt) && this.allDay == calendarContent.allDay && Intrinsics.e(this.rrule, calendarContent.rrule) && Intrinsics.e(this.location, calendarContent.location) && Intrinsics.e(this.tagMembers, calendarContent.tagMembers) && Intrinsics.e(this.buttonList, calendarContent.buttonList);
    }

    public final ZonedDateTime f(String time) {
        return q.a.a(time, this.allDay ? null : ZoneId.systemDefault().toString());
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getEndAt() {
        return this.endAt;
    }

    public final String h(long talkUserId, String userNickName) {
        String strB;
        Friend friendP = C.a.p(talkUserId);
        if (friendP == null) {
            friendP = Friend.INSTANCE.d(talkUserId);
            friendP.S1(userNickName == null ? new String() : userNickName);
        }
        if (friendP.getId() > 0 && userNickName != null && userNickName.length() != 0 && !friendP.E0() && (strB = friendP.b()) != null && strB.length() != 0) {
            return friendP.b();
        }
        String string = App.I.a().getString(2132026088);
        Intrinsics.i(string, "getString(...)");
        return string;
    }

    public int hashCode() {
        String str = this.eId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.alarmMin)) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subject;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CalendarUser calendarUser = this.ownerUser;
        int iHashCode4 = (iHashCode3 + (calendarUser == null ? 0 : calendarUser.hashCode())) * 31;
        String str4 = this.timeZone;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.lunar)) * 31;
        String str5 = this.startAt;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.endAt;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.allDay)) * 31;
        String str7 = this.rrule;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        CalendarLocation calendarLocation = this.location;
        int iHashCode9 = (iHashCode8 + (calendarLocation == null ? 0 : calendarLocation.hashCode())) * 31;
        List<CalendarUser> list = this.tagMembers;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        List<CalendarButtonListItem> list2 = this.buttonList;
        return iHashCode10 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String i() {
        switch (this.type) {
            case 1:
                String string = App.I.a().getString(2132018226);
                Intrinsics.i(string, "getString(...)");
                return string;
            case 2:
                String string2 = App.I.a().getString(2132018224);
                Intrinsics.i(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = App.I.a().getString(2132018222);
                Intrinsics.i(string3, "getString(...)");
                return string3;
            case 4:
                if (this.allDay) {
                    int i = this.alarmMin;
                    if (i <= 0) {
                        String string4 = App.I.a().getString(2132018217);
                        Intrinsics.i(string4, "getString(...)");
                        return string4;
                    }
                    int i2 = i % 1440;
                    int i3 = i / 1440;
                    if (i2 > 0) {
                        i3++;
                    }
                    if (i3 < 7 || i3 % 7 != 0) {
                        String string5 = App.I.a().getString(2132018212, Integer.valueOf(i3));
                        Intrinsics.g(string5);
                        return string5;
                    }
                    String string6 = App.I.a().getString(2132018218, Integer.valueOf(i3 / 7));
                    Intrinsics.g(string6);
                    return string6;
                }
                int i4 = this.alarmMin;
                if (i4 >= 10080 && i4 % 10080 == 0) {
                    String string7 = App.I.a().getString(2132018218, Integer.valueOf(this.alarmMin / 10080));
                    Intrinsics.i(string7, "getString(...)");
                    return string7;
                }
                if (i4 >= 1440 && i4 % 1440 == 0) {
                    String string8 = App.I.a().getString(2132018212, Integer.valueOf(this.alarmMin / 1440));
                    Intrinsics.i(string8, "getString(...)");
                    return string8;
                }
                if (i4 >= 60 && i4 % 60 == 0) {
                    String string9 = App.I.a().getString(2132018213, Integer.valueOf(this.alarmMin / 60));
                    Intrinsics.i(string9, "getString(...)");
                    return string9;
                }
                if (i4 > 0) {
                    String string10 = App.I.a().getString(2132018215, Integer.valueOf(this.alarmMin));
                    Intrinsics.i(string10, "getString(...)");
                    return string10;
                }
                if (i4 == 0) {
                    String string11 = App.I.a().getString(2132018216);
                    Intrinsics.i(string11, "getString(...)");
                    return string11;
                }
                String string12 = App.I.a().getString(2132018217);
                Intrinsics.i(string12, "getString(...)");
                return string12;
            case 5:
                String string13 = App.I.a().getString(2132018228);
                Intrinsics.i(string13, "getString(...)");
                return string13;
            case 6:
                String string14 = App.I.a().getString(2132018211);
                Intrinsics.i(string14, "getString(...)");
                return string14;
            case 7:
                int i5 = this.alarmMin;
                if (i5 <= 0) {
                    String string15 = App.I.a().getString(2132018220);
                    Intrinsics.i(string15, "getString(...)");
                    return string15;
                }
                int i6 = i5 % 1440;
                int i7 = i5 / 1440;
                if (i6 > 0) {
                    i7++;
                }
                if (i7 < 7 || i7 % 7 != 0) {
                    String string16 = App.I.a().getString(2132018219, Integer.valueOf(i7));
                    Intrinsics.g(string16);
                    return string16;
                }
                String string17 = App.I.a().getString(2132018221, Integer.valueOf(i7 / 7));
                Intrinsics.g(string17);
                return string17;
            default:
                return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String j(boolean r3) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.model.content.calendar.CalendarContent.j(boolean):java.lang.String");
    }

    public final String k(String time) {
        return t.A().getBubbleHelper().b(f(time));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String l() {
        /*
            Method dump skipped, instruction units count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.model.content.calendar.CalendarContent.l():java.lang.String");
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final CalendarUser getOwnerUser() {
        return this.ownerUser;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getStartAt() {
        return this.startAt;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    public final List<CalendarUser> p() {
        return this.tagMembers;
    }

    public final long q(String time) {
        return q.a.b(time, ZoneId.systemDefault().toString());
    }

    public final String r(String time) {
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(q(time)), ZoneId.systemDefault());
        Intrinsics.i(zonedDateTimeOfInstant, "ofInstant(...)");
        return c.g(zonedDateTimeOfInstant);
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getTimeZone() {
        return this.timeZone;
    }

    public final String t() {
        String str;
        String str2;
        CalendarUser calendarUser;
        if (this.type != 7) {
            String str3 = this.subject;
            if (str3 == null || StringsKt__StringsKt.z0(str3) || (str = this.subject) == null) {
                return null;
            }
            return StringsKt__StringsKt.K1(str).toString();
        }
        List<CalendarUser> list = this.tagMembers;
        if (list != null && (calendarUser = (CalendarUser) CollectionsKt.getOrNull(list, 0)) != null) {
            String string = App.I.a().getString(2132018365, h(calendarUser.getTalkUserId(), calendarUser.getNickName()));
            if (string != null) {
                return string;
            }
        }
        String str4 = this.subject;
        if (str4 == null || StringsKt__StringsKt.z0(str4) || (str2 = this.subject) == null) {
            return null;
        }
        return StringsKt__StringsKt.K1(str2).toString();
    }

    public String toString() {
        return "CalendarContent(eId=" + this.eId + ", type=" + this.type + ", alarmMin=" + this.alarmMin + ", icon=" + this.icon + ", subject=" + this.subject + ", ownerUser=" + this.ownerUser + ", timeZone=" + this.timeZone + ", lunar=" + this.lunar + ", startAt=" + this.startAt + ", endAt=" + this.endAt + ", allDay=" + this.allDay + ", rrule=" + this.rrule + ", location=" + this.location + ", tagMembers=" + this.tagMembers + ", buttonList=" + this.buttonList + ")";
    }

    public final boolean u() {
        String str;
        String str2;
        int i = this.type;
        if (i == -1) {
            return false;
        }
        if ((i == 4 && this.alarmMin == -1) || (str = this.startAt) == null || StringsKt__StringsKt.z0(str) || (str2 = this.subject) == null || StringsKt__StringsKt.z0(str2)) {
            return false;
        }
        CalendarUser calendarUser = this.ownerUser;
        if (calendarUser != null) {
            Intrinsics.g(calendarUser);
            if (!calendarUser.c()) {
                return false;
            }
        }
        String str3 = this.icon;
        if (str3 == null || StringsKt__StringsKt.z0(str3)) {
            return false;
        }
        CalendarLocation calendarLocation = this.location;
        if (calendarLocation != null) {
            Intrinsics.g(calendarLocation);
            if (!calendarLocation.b()) {
                return false;
            }
        }
        List<CalendarButtonListItem> list = this.buttonList;
        if (list != null) {
            Intrinsics.g(list);
            List<CalendarButtonListItem> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (!((CalendarButtonListItem) it.next()).j()) {
                        return false;
                    }
                }
            }
        }
        List<CalendarUser> list3 = this.tagMembers;
        if (list3 == null) {
            return true;
        }
        Intrinsics.g(list3);
        List<CalendarUser> list4 = list3;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            return true;
        }
        Iterator<T> it2 = list4.iterator();
        while (it2.hasNext()) {
            if (!((CalendarUser) it2.next()).c()) {
                return false;
            }
        }
        return true;
    }

    public /* synthetic */ CalendarContent(int i, String str, int i2, int i3, String str2, String str3, CalendarUser calendarUser, String str4, boolean z, String str5, String str6, boolean z2, String str7, CalendarLocation calendarLocation, List list, List list2, T0 t0) {
        if ((i & 1) == 0) {
            this.eId = null;
        } else {
            this.eId = str;
        }
        if ((i & 2) == 0) {
            this.type = -1;
        } else {
            this.type = i2;
        }
        if ((i & 4) == 0) {
            this.alarmMin = -1;
        } else {
            this.alarmMin = i3;
        }
        if ((i & 8) == 0) {
            this.icon = null;
        } else {
            this.icon = str2;
        }
        if ((i & 16) == 0) {
            this.subject = null;
        } else {
            this.subject = str3;
        }
        if ((i & 32) == 0) {
            this.ownerUser = null;
        } else {
            this.ownerUser = calendarUser;
        }
        if ((i & 64) == 0) {
            this.timeZone = null;
        } else {
            this.timeZone = str4;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.lunar = false;
        } else {
            this.lunar = z;
        }
        if ((i & 256) == 0) {
            this.startAt = null;
        } else {
            this.startAt = str5;
        }
        if ((i & 512) == 0) {
            this.endAt = null;
        } else {
            this.endAt = str6;
        }
        if ((i & 1024) == 0) {
            this.allDay = false;
        } else {
            this.allDay = z2;
        }
        if ((i & 2048) == 0) {
            this.rrule = null;
        } else {
            this.rrule = str7;
        }
        if ((i & 4096) == 0) {
            this.location = null;
        } else {
            this.location = calendarLocation;
        }
        if ((i & 8192) == 0) {
            this.tagMembers = null;
        } else {
            this.tagMembers = list;
        }
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.buttonList = null;
        } else {
            this.buttonList = list2;
        }
    }

    public CalendarContent(String str, int i, int i2, String str2, String str3, CalendarUser calendarUser, String str4, boolean z, String str5, String str6, boolean z2, String str7, CalendarLocation calendarLocation, List<CalendarUser> list, List<CalendarButtonListItem> list2) {
        this.eId = str;
        this.type = i;
        this.alarmMin = i2;
        this.icon = str2;
        this.subject = str3;
        this.ownerUser = calendarUser;
        this.timeZone = str4;
        this.lunar = z;
        this.startAt = str5;
        this.endAt = str6;
        this.allDay = z2;
        this.rrule = str7;
        this.location = calendarLocation;
        this.tagMembers = list;
        this.buttonList = list2;
    }

    public /* synthetic */ CalendarContent(String str, int i, int i2, String str2, String str3, CalendarUser calendarUser, String str4, boolean z, String str5, String str6, boolean z2, String str7, CalendarLocation calendarLocation, List list, List list2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? -1 : i, (i3 & 4) == 0 ? i2 : -1, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : calendarUser, (i3 & 64) != 0 ? null : str4, (i3 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? false : z, (i3 & 256) != 0 ? null : str5, (i3 & 512) != 0 ? null : str6, (i3 & 1024) == 0 ? z2 : false, (i3 & 2048) != 0 ? null : str7, (i3 & 4096) != 0 ? null : calendarLocation, (i3 & 8192) != 0 ? null : list, (i3 & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? null : list2);
    }
}
