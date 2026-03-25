package com.kakao.talk.bubble.plusleverage.model.content.calendar;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import Sz0.t;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.plusleverage.model.content.calendar.PlusCalendarButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.content.calendar.PlusCalendarLocation;
import com.kakao.talk.bubble.plusleverage.model.content.calendar.PlusOwnerUser;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: PlusCalendarContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bS\b\u0007\u0018\u0000 u2\u00020\u0001:\u0002u+B\u00ad\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018B¥\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0017\u0010\u001dJ'\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\f¢\u0006\u0004\b)\u0010*R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b0\u00101\u001a\u0004\b-\u0010'\"\u0004\b.\u0010/R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b)\u00102\u0012\u0004\b7\u00101\u001a\u0004\b3\u00104\"\u0004\b5\u00106R(\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u00102\u0012\u0004\b:\u00101\u001a\u0004\b8\u00104\"\u0004\b9\u00106R*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b$\u0010,\u0012\u0004\b=\u00101\u001a\u0004\b;\u0010'\"\u0004\b<\u0010/R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b>\u0010,\u0012\u0004\bA\u00101\u001a\u0004\b?\u0010'\"\u0004\b@\u0010/R*\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bB\u0010C\u0012\u0004\bH\u00101\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bI\u0010,\u0012\u0004\bL\u00101\u001a\u0004\bJ\u0010'\"\u0004\bK\u0010/R(\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bM\u0010N\u0012\u0004\bS\u00101\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR*\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bT\u0010,\u0012\u0004\bW\u00101\u001a\u0004\bU\u0010'\"\u0004\bV\u0010/R*\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bX\u0010,\u0012\u0004\b[\u00101\u001a\u0004\bY\u0010'\"\u0004\bZ\u0010/R(\u0010\u0010\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\\\u0010N\u0012\u0004\b_\u00101\u001a\u0004\b]\u0010P\"\u0004\b^\u0010RR*\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b`\u0010,\u0012\u0004\bc\u00101\u001a\u0004\ba\u0010'\"\u0004\bb\u0010/R*\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bd\u0010e\u0012\u0004\bj\u00101\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR(\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bk\u0010l\u0012\u0004\bo\u00101\u001a\u0004\bm\u0010nR0\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bp\u0010l\u0012\u0004\bt\u00101\u001a\u0004\bq\u0010n\"\u0004\br\u0010s¨\u0006v"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarContent;", "", "", "eId", "", "type", "alarmMin", "icon", "subject", "Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusOwnerUser;", "ownerUser", "timeZone", "", "lunar", "startAt", "endAt", "allDay", "rrule", "Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarLocation;", "location", "", "Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarButtonListItem;", "buttonListParam", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusOwnerUser;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarLocation;Ljava/util/List;)V", "seen0", "buttonList", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusOwnerUser;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarLocation;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "c", "()Ljava/lang/String;", "narrative", "b", "(Z)Ljava/lang/String;", "a", "Ljava/lang/String;", "getEId", "setEId", "(Ljava/lang/String;)V", "getEId$annotations", "()V", "I", "getType", "()I", "setType", "(I)V", "getType$annotations", "getAlarmMin", "setAlarmMin", "getAlarmMin$annotations", "getIcon", "setIcon", "getIcon$annotations", "e", "getSubject", "setSubject", "getSubject$annotations", "f", "Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusOwnerUser;", "getOwnerUser", "()Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusOwnerUser;", "setOwnerUser", "(Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusOwnerUser;)V", "getOwnerUser$annotations", "g", "getTimeZone", "setTimeZone", "getTimeZone$annotations", "h", "Z", "getLunar", "()Z", "setLunar", "(Z)V", "getLunar$annotations", "i", "getStartAt", "setStartAt", "getStartAt$annotations", "j", "getEndAt", "setEndAt", "getEndAt$annotations", "k", "getAllDay", "setAllDay", "getAllDay$annotations", "l", "getRrule", "setRrule", "getRrule$annotations", "m", "Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarLocation;", "getLocation", "()Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarLocation;", "setLocation", "(Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarLocation;)V", "getLocation$annotations", "n", "Ljava/util/List;", "getButtonListParam", "()Ljava/util/List;", "getButtonListParam$annotations", "o", "getButtonList", "setButtonList", "(Ljava/util/List;)V", "getButtonList$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PlusCalendarContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int p = 8;

    @JvmField
    public static final KSerializer<Object>[] q = {null, null, null, null, null, null, null, null, null, null, null, null, null, new f<>(PlusCalendarButtonListItem.a.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String eId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int alarmMin;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String icon;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String subject;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public PlusOwnerUser ownerUser;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String timeZone;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean lunar;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String startAt;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String endAt;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean allDay;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public String rrule;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public PlusCalendarLocation location;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final List<PlusCalendarButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public List<PlusCalendarButtonListItem> buttonList;

    /* JADX INFO: compiled from: PlusCalendarContent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarContent$Companion;", "", "<init>", "()V", "TYPE_INVITE", "", "TYPE_CHANGE", "TYPE_CANCEL", "TYPE_ALARM", "TYPE_SHARE", "TYPE_ADD", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PlusCalendarContent> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    public PlusCalendarContent() {
        this((String) null, 0, 0, (String) null, (String) null, (PlusOwnerUser) null, (String) null, false, (String) null, (String) null, false, (String) null, (PlusCalendarLocation) null, (List) null, 16383, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void d(PlusCalendarContent self, d output, SerialDescriptor serialDesc) {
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
            output.z(serialDesc, 5, PlusOwnerUser.a.a, self.ownerUser);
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
            output.z(serialDesc, 12, PlusCalendarLocation.a.a, self.location);
        }
        if (!output.o(serialDesc, 13) && Intrinsics.e(self.buttonList, self.buttonListParam)) {
            return;
        }
        output.z(serialDesc, 13, pVarArr[13], self.buttonList);
    }

    public final String b(boolean narrative) {
        String str;
        if (narrative) {
            return c();
        }
        if (t.u(this.subject)) {
            String str2 = this.subject;
            str = " : " + (str2 != null ? StringsKt__StringsKt.K1(str2).toString() : null);
        } else {
            str = "";
        }
        switch (this.type) {
            case 1:
                return App.I.a().getString(2132018227) + str;
            case 2:
                return App.I.a().getString(2132018225) + str;
            case 3:
                return App.I.a().getString(2132018223) + str;
            case 4:
                return App.I.a().getString(2132018214) + str;
            case 5:
                return App.I.a().getString(2132018229) + str;
            case 6:
                return App.I.a().getString(2132018210) + str;
            default:
                return App.I.a().getString(2132018210) + str;
        }
    }

    public final String c() {
        String str;
        if (t.u(this.subject)) {
            String str2 = this.subject;
            str = " " + (str2 != null ? StringsKt__StringsKt.K1(str2).toString() : null);
        } else {
            str = "";
        }
        switch (this.type) {
            case 1:
                return "[" + App.I.a().getString(2132018227) + "] " + str;
            case 2:
                return "[" + App.I.a().getString(2132018225) + "] " + str;
            case 3:
                return "[" + App.I.a().getString(2132018223) + "] " + str;
            case 4:
                if (this.allDay) {
                    int i = this.alarmMin;
                    if (i <= 0) {
                        return "[" + App.I.a().getString(2132018356) + "] " + str;
                    }
                    int i2 = i % 1440;
                    int i3 = i / 1440;
                    if (i2 > 0) {
                        i3++;
                    }
                    if (i3 < 7 || i3 % 7 != 0) {
                        return "[" + App.I.a().getString(2132018078, Integer.valueOf(i3)) + "] " + str;
                    }
                    return "[" + App.I.a().getString(2132018081, Integer.valueOf(i3 / 7)) + "] " + str;
                }
                int i4 = this.alarmMin;
                if (i4 >= 10080 && i4 % 10080 == 0) {
                    return "[" + App.I.a().getString(2132018081, Integer.valueOf(this.alarmMin / 10080)) + "] " + str;
                }
                if (i4 >= 1440 && i4 % 1440 == 0) {
                    return "[" + App.I.a().getString(2132018078, Integer.valueOf(this.alarmMin / 1440)) + "] " + str;
                }
                if (i4 >= 60 && i4 % 60 == 0) {
                    return "[" + App.I.a().getString(2132018079, Integer.valueOf(this.alarmMin / 60)) + "] " + str;
                }
                if (i4 > 0) {
                    return "[" + App.I.a().getString(2132018080, Integer.valueOf(this.alarmMin)) + "] " + str;
                }
                if (i4 == 0) {
                    return "[" + App.I.a().getString(2132018082) + "] " + str;
                }
                return "[" + App.I.a().getString(2132018356) + "] " + str;
            case 5:
                return "[" + App.I.a().getString(2132018229) + "] " + str;
            case 6:
                return "[" + App.I.a().getString(2132018210) + "] " + str;
            default:
                return "";
        }
    }

    public /* synthetic */ PlusCalendarContent(int i, String str, int i2, int i3, String str2, String str3, PlusOwnerUser plusOwnerUser, String str4, boolean z, String str5, String str6, boolean z2, String str7, PlusCalendarLocation plusCalendarLocation, List list, T0 t0) {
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
            this.ownerUser = plusOwnerUser;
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
            this.location = plusCalendarLocation;
        }
        this.buttonListParam = null;
        if ((i & 8192) == 0) {
            this.buttonList = null;
        } else {
            this.buttonList = list;
        }
    }

    public PlusCalendarContent(String str, int i, int i2, String str2, String str3, PlusOwnerUser plusOwnerUser, String str4, boolean z, String str5, String str6, boolean z2, String str7, PlusCalendarLocation plusCalendarLocation, List<PlusCalendarButtonListItem> list) {
        this.eId = str;
        this.type = i;
        this.alarmMin = i2;
        this.icon = str2;
        this.subject = str3;
        this.ownerUser = plusOwnerUser;
        this.timeZone = str4;
        this.lunar = z;
        this.startAt = str5;
        this.endAt = str6;
        this.allDay = z2;
        this.rrule = str7;
        this.location = plusCalendarLocation;
        this.buttonListParam = list;
        this.buttonList = list;
    }

    public /* synthetic */ PlusCalendarContent(String str, int i, int i2, String str2, String str3, PlusOwnerUser plusOwnerUser, String str4, boolean z, String str5, String str6, boolean z2, String str7, PlusCalendarLocation plusCalendarLocation, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? -1 : i, (i3 & 4) == 0 ? i2 : -1, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : plusOwnerUser, (i3 & 64) != 0 ? null : str4, (i3 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? false : z, (i3 & 256) != 0 ? null : str5, (i3 & 512) != 0 ? null : str6, (i3 & 1024) == 0 ? z2 : false, (i3 & 2048) != 0 ? null : str7, (i3 & 4096) != 0 ? null : plusCalendarLocation, (i3 & 8192) != 0 ? null : list);
    }
}
