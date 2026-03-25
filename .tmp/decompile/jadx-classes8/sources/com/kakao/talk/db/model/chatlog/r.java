package com.kakao.talk.db.model.chatlog;

import L00.z0;
import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import com.kakao.talk.application.App;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.db.model.PostObject;
import com.kakao.talk.moim.model.PostContent;
import com.kakao.talk.moim.model.Scrap;
import fO.f;
import java.util.Date;
import java.util.List;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C1072I;
import ry0.C2540a;
import ry0.C2603J0;
import ry0.C2730t;

/* JADX INFO: compiled from: PostChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR0\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/r;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "x0", "", "B", "()Ljava/lang/String;", "", "w2", "()Z", "", "Lcom/kakao/talk/db/model/PostObject;", "value", "i2", "Ljava/util/List;", "v2", "()Ljava/util/List;", "postObjects", "Lgs/a;", "x2", "Lgs/a;", "chatLogVersion", "y2", "Ljava/lang/String;", "displayMessage", "isUnknown", "A2", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
@SourceDebugExtension
public final class r extends c {

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int B2 = 8;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public List<? extends PostObject> postObjects = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public C2540a chatLogVersion;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public String displayMessage;

    /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.r$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PostChatLog.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/r$a;", "", "<init>", "()V", "", "Lcom/kakao/talk/db/model/PostObject;", "postObjects", "", "g", "(Ljava/util/List;)Z", "Lhp/t;", "chat", "", "a", "(Lhp/t;Ljava/util/List;)Ljava/lang/CharSequence;", "Landroid/net/Uri;", "f", "(Ljava/util/List;)Landroid/net/Uri;", "Lcom/kakao/talk/db/model/PostObject$Schedule;", "schedule", "", "e", "(Lcom/kakao/talk/db/model/PostObject$Schedule;)Ljava/lang/String;", "Lcom/kakao/talk/db/model/PostObject$Polls;", "polls", "Lcom/kakao/talk/db/model/PostObject$Header;", "header", "c", "(Lcom/kakao/talk/db/model/PostObject$Polls;Lcom/kakao/talk/db/model/PostObject$Header;)Ljava/lang/String;", "Lcom/kakao/talk/db/model/PostObject$Poll;", "poll", "b", "(Lcom/kakao/talk/db/model/PostObject$Poll;Lcom/kakao/talk/db/model/PostObject$Header;)Ljava/lang/String;", "Lcom/kakao/talk/db/model/PostObject$Quiz;", "quiz", "d", "(Lcom/kakao/talk/db/model/PostObject$Quiz;)Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CharSequence a(C2730t chat, List<? extends PostObject> postObjects) {
            PostObject.Header header;
            if (g(postObjects)) {
                String string = App.I.a().getString(2132025508);
                Intrinsics.i(string, "getString(...)");
                return string;
            }
            int size = postObjects != null ? postObjects.size() : 0;
            List<? extends PostObject> list = postObjects;
            if (list == null || list.isEmpty()) {
                String string2 = App.I.a().getString(2132021299);
                Intrinsics.i(string2, "getString(...)");
                return string2;
            }
            if (postObjects.get(0).getType() == 3) {
                PostObject postObject = postObjects.get(0);
                Intrinsics.h(postObject, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Header");
                header = (PostObject.Header) postObject;
                int subtype = header.getSubtype();
                int i = subtype != 1 ? subtype != 2 ? 0 : 2132025513 : 2132025512;
                if (i != 0) {
                    String string3 = App.I.a().getString(i);
                    Intrinsics.i(string3, "getString(...)");
                    PostObject.Companion companion = PostObject.INSTANCE;
                    CharSequence charSequenceD = companion.d(chat, postObjects);
                    if (charSequenceD == null || charSequenceD.length() == 0) {
                        String strE = companion.e(postObjects);
                        if (strE == null) {
                            return string3;
                        }
                        return string3 + ": " + strE;
                    }
                    if (!(charSequenceD instanceof Spanned)) {
                        return string3 + ": " + ((Object) charSequenceD);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) (string3 + ": "));
                    spannableStringBuilder.append(charSequenceD);
                    return new SpannedString(spannableStringBuilder);
                }
            } else {
                header = null;
            }
            String string4 = "";
            PostObject.Text text = null;
            PostObject.Scrap scrap = null;
            PostObject.Sticon sticon = null;
            for (int i2 = 0; i2 < size; i2++) {
                PostObject postObject2 = postObjects.get(i2);
                int type = postObject2.getType();
                if (type != 1) {
                    switch (type) {
                        case 4:
                            Intrinsics.h(postObject2, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Sticon");
                            sticon = (PostObject.Sticon) postObject2;
                            break;
                        case 5:
                            string4 = App.I.a().getString(2132025510);
                            break;
                        case 6:
                            string4 = App.I.a().getString(2132025511);
                            break;
                        case 7:
                            string4 = App.I.a().getString(2132025509);
                            break;
                        case 8:
                            Intrinsics.h(postObject2, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Schedule");
                            return e((PostObject.Schedule) postObject2);
                        case 9:
                            Intrinsics.h(postObject2, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Poll");
                            return b((PostObject.Poll) postObject2, header);
                        case 10:
                            Intrinsics.h(postObject2, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Scrap");
                            scrap = (PostObject.Scrap) postObject2;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            Intrinsics.h(postObject2, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Polls");
                            return c((PostObject.Polls) postObject2, header);
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            Intrinsics.h(postObject2, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Quiz");
                            return d((PostObject.Quiz) postObject2);
                    }
                } else {
                    if (string4.length() == 0) {
                        string4 = App.I.a().getString(2132025508);
                    }
                    Intrinsics.h(postObject2, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Text");
                    text = (PostObject.Text) postObject2;
                }
            }
            if (text != null) {
                CharSequence charSequenceI = text.i().size() > 0 ? PostContent.a.i(text.i(), new NN.c(1.0f, false, new fO.l(chat))) : String.valueOf(text.getContent());
                if (!(charSequenceI instanceof Spanned)) {
                    return ((Object) string4) + ": " + ((Object) charSequenceI);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) (((Object) string4) + ": "));
                spannableStringBuilder2.append(charSequenceI);
                return new SpannedString(spannableStringBuilder2);
            }
            if (string4.length() == 0 && scrap != null) {
                String string5 = App.I.a().getString(2132025508);
                Scrap scrap2 = scrap.getScrap();
                return string5 + ": " + (scrap2 != null ? scrap2.D : null);
            }
            if (string4.length() != 0 || sticon == null) {
                return string4;
            }
            return App.I.a().getString(2132025508) + ": " + sticon.getContentMessage();
        }

        public final String b(PostObject.Poll poll, PostObject.Header header) {
            if (header != null && header.getSubtype() == 8) {
                String string = App.I.a().getString(2132019761, poll.getTitle());
                Intrinsics.i(string, "getString(...)");
                return string;
            }
            int subtype = poll.getSubtype();
            if (subtype == 1) {
                String string2 = App.I.a().getString(2132019763, poll.getTitle());
                Intrinsics.i(string2, "getString(...)");
                return string2;
            }
            if (subtype == 2) {
                String string3 = App.I.a().getString(2132019757, poll.getTitle());
                Intrinsics.i(string3, "getString(...)");
                return string3;
            }
            if (subtype != 4) {
                String title = poll.getTitle();
                return title == null ? "" : title;
            }
            String string4 = App.I.a().getString(2132019762, poll.getTitle());
            Intrinsics.i(string4, "getString(...)");
            return string4;
        }

        public final String c(PostObject.Polls polls, PostObject.Header header) {
            PostObject.PollDetail pollDetail = (PostObject.PollDetail) CollectionsKt.firstOrNull(polls.j());
            String title = pollDetail != null ? pollDetail.getTitle() : null;
            if (title != null && title.length() != 0 && polls.j().size() > 1) {
                title = title + App.I.a().getString(2132021455, Integer.valueOf(polls.j().size() - 1));
            }
            if (header != null && header.getSubtype() == 8) {
                String string = App.I.a().getString(2132019761, title);
                Intrinsics.i(string, "getString(...)");
                return string;
            }
            int subtype = polls.getSubtype();
            if (subtype == 1) {
                String string2 = App.I.a().getString(2132019763, title);
                Intrinsics.i(string2, "getString(...)");
                return string2;
            }
            if (subtype == 2) {
                String string3 = App.I.a().getString(2132019757, title);
                Intrinsics.i(string3, "getString(...)");
                return string3;
            }
            if (subtype != 4) {
                return title == null ? "" : title;
            }
            String string4 = App.I.a().getString(2132019762, title);
            Intrinsics.i(string4, "getString(...)");
            return string4;
        }

        public final String d(PostObject.Quiz quiz) {
            PostObject.QuizDetail quizDetail = (PostObject.QuizDetail) CollectionsKt.firstOrNull(quiz.i());
            String title = quizDetail != null ? quizDetail.getTitle() : null;
            int subtype = quiz.getSubtype();
            if (subtype == 1) {
                String string = App.I.a().getString(2132019764, title);
                Intrinsics.i(string, "getString(...)");
                return string;
            }
            if (subtype == 2) {
                String string2 = App.I.a().getString(2132019758, title);
                Intrinsics.i(string2, "getString(...)");
                return string2;
            }
            if (subtype != 3) {
                return title == null ? "" : title;
            }
            String string3 = App.I.a().getString(2132019760, title);
            Intrinsics.i(string3, "getString(...)");
            return string3;
        }

        public final String e(PostObject.Schedule schedule) {
            int subtype = schedule.getSubtype();
            if (subtype == 1) {
                String string = App.I.a().getString(2132019765, schedule.getTitle());
                Intrinsics.i(string, "getString(...)");
                return string;
            }
            if (subtype == 2) {
                String string2 = App.I.a().getString(2132019768, schedule.getTitle());
                Intrinsics.i(string2, "getString(...)");
                return string2;
            }
            if (subtype == 3) {
                f.a aVar = fO.f.a;
                Date startAt = schedule.getStartAt();
                Intrinsics.g(startAt);
                if (aVar.j(startAt, schedule.getEndAt())) {
                    String string3 = App.I.a().getString(2132019766, schedule.getTitle());
                    Intrinsics.g(string3);
                    return string3;
                }
                String string4 = App.I.a().getString(2132019759, schedule.getTitle());
                Intrinsics.g(string4);
                return string4;
            }
            if (subtype != 4) {
                schedule.getSubtype();
                String title = schedule.getTitle();
                return title == null ? "" : title;
            }
            Date startAt2 = schedule.getStartAt();
            Intrinsics.g(startAt2);
            Date alarmAt = schedule.getAlarmAt();
            Intrinsics.g(alarmAt);
            String string5 = App.I.a().getString(2132019767, z0.E(startAt2, alarmAt), schedule.getTitle());
            Intrinsics.g(string5);
            return string5;
        }

        public final Uri f(List<? extends PostObject> postObjects) {
            Intrinsics.j(postObjects, "postObjects");
            int size = postObjects.size();
            for (int i = 0; i < size; i++) {
                if (postObjects.get(i).getType() == 2) {
                    PostObject postObject = postObjects.get(i);
                    Intrinsics.h(postObject, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Button");
                    PostObject.Button button = (PostObject.Button) postObject;
                    String url = button.getUrl();
                    if (url != null && url.length() != 0) {
                        return Uri.parse(button.getUrl());
                    }
                }
            }
            return null;
        }

        public final boolean g(List<? extends PostObject> postObjects) {
            List<? extends PostObject> list = postObjects;
            if (list != null && !list.isEmpty()) {
                int size = postObjects.size();
                for (int i = 0; i < size; i++) {
                    if (postObjects.get(i).getIsUnknown()) {
                        return true;
                    }
                }
            }
            return false;
        }

        public Companion() {
        }
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: B */
    public String getDisplayMessage() {
        String str = this.displayMessage;
        return str == null ? "" : str;
    }

    public final List<PostObject> v2() {
        return this.postObjects;
    }

    public final boolean w2() {
        Object objB;
        String and;
        KotlinVersion kotlinVersionA = C1072I.a("26.2.1");
        try {
            Result.Companion companion = Result.D;
            C2540a c2540a = this.chatLogVersion;
            objB = Result.b((c2540a == null || (and = c2540a.getAnd()) == null) ? null : C1072I.a(and));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        KotlinVersion kotlinVersion = (KotlinVersion) (Result.g(objB) ? null : objB);
        return kotlinVersion != null && kotlinVersionA.a(kotlinVersion) >= 0;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        try {
            String attachment = getAttachment();
            if (attachment != null) {
                if (StringsKt__StringsKt.z0(attachment)) {
                    this.displayMessage = App.I.a().getString(2132025508);
                    return;
                }
                JSONObject jSONObject = new JSONObject(attachment);
                this.postObjects = CollectionsKt.emptyList();
                if (jSONObject.has("os")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("os");
                    PostObject.Companion companion = PostObject.INSTANCE;
                    Intrinsics.g(jSONArray);
                    this.postObjects = companion.h(jSONArray);
                }
                if (jSONObject.has("version")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("version");
                    Intrinsics.g(jSONObject2);
                    this.chatLogVersion = new C2540a(jSONObject2);
                }
                this.displayMessage = INSTANCE.a(C2603J0.INSTANCE.j().d0(getChatRoomId()), this.postObjects).toString();
            }
        } catch (JSONException unused) {
        }
    }

    public final boolean x2() {
        return INSTANCE.g(this.postObjects) && !w2();
    }
}
