package ry0;

import Op.c;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Gp.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SendBroadcastUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u001f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"LGp/e;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "TEXT", "PHOTO", "VIDEO", "CONTACT", "AUDIO", "LINK", "SCHEDULE", "VOTE", "LOCATION", "PROFILE", "FILE", "SHARP_SEARCH", "POST", "MULTI_PHOTO", "LEVERAGE", "ALIM_TALK", "SCHEDULE_FOR_OPEN_LINK", "VOTE_FOR_OPEN_LINK", "POST_FOR_OPEN_LINK", "SHORT_FORM", "UNIVERSAL", "OTHER", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC0700e {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0700e[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int value;
    public static final EnumC0700e TEXT = new EnumC0700e("TEXT", 0, 1);
    public static final EnumC0700e PHOTO = new EnumC0700e("PHOTO", 1, 2);
    public static final EnumC0700e VIDEO = new EnumC0700e("VIDEO", 2, 3);
    public static final EnumC0700e CONTACT = new EnumC0700e("CONTACT", 3, 4);
    public static final EnumC0700e AUDIO = new EnumC0700e("AUDIO", 4, 5);
    public static final EnumC0700e LINK = new EnumC0700e("LINK", 5, 9);
    public static final EnumC0700e SCHEDULE = new EnumC0700e("SCHEDULE", 6, 13);
    public static final EnumC0700e VOTE = new EnumC0700e("VOTE", 7, 14);
    public static final EnumC0700e LOCATION = new EnumC0700e("LOCATION", 8, 16);
    public static final EnumC0700e PROFILE = new EnumC0700e("PROFILE", 9, 17);
    public static final EnumC0700e FILE = new EnumC0700e("FILE", 10, 18);
    public static final EnumC0700e SHARP_SEARCH = new EnumC0700e("SHARP_SEARCH", 11, 23);
    public static final EnumC0700e POST = new EnumC0700e("POST", 12, 24);
    public static final EnumC0700e MULTI_PHOTO = new EnumC0700e("MULTI_PHOTO", 13, 27);
    public static final EnumC0700e LEVERAGE = new EnumC0700e("LEVERAGE", 14, 71);
    public static final EnumC0700e ALIM_TALK = new EnumC0700e("ALIM_TALK", 15, 72);
    public static final EnumC0700e SCHEDULE_FOR_OPEN_LINK = new EnumC0700e("SCHEDULE_FOR_OPEN_LINK", 16, 96);
    public static final EnumC0700e VOTE_FOR_OPEN_LINK = new EnumC0700e("VOTE_FOR_OPEN_LINK", 17, 97);
    public static final EnumC0700e POST_FOR_OPEN_LINK = new EnumC0700e("POST_FOR_OPEN_LINK", 18, 98);
    public static final EnumC0700e SHORT_FORM = new EnumC0700e("SHORT_FORM", 19, 99);
    public static final EnumC0700e UNIVERSAL = new EnumC0700e("UNIVERSAL", 20, 100);
    public static final EnumC0700e OTHER = new EnumC0700e("OTHER", 21, 0);

    /* JADX INFO: renamed from: Gp.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SendBroadcastUseCase.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LGp/e$a;", "", "<init>", "()V", "LOp/c;", "chatMessageType", "Lorg/json/JSONObject;", "attachment", "LGp/e;", "c", "(LOp/c;Lorg/json/JSONObject;)LGp/e;", "jsonObject", "", "targetKey", "targetValue", "", "a", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: Gp.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SendBroadcastUseCase.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0039a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.Photo.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.MultiPhoto.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[c.Text.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[c.Link.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[c.Schedule.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[c.Vote.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[c.Location.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[c.Profile.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[c.Video.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[c.File.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[c.Contact.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[c.Audio.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[c.SharpSearch.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[c.Post.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[c.PostForOpenLink.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[c.VoteForOpenLink.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[c.ScheduleForOpenLink.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[c.Alimtalk.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[c.Leverage.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[c.Universal.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final boolean b(String str, String str2, Object obj) throws JSONException {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.has(str)) {
                    Object obj2 = jSONObject.get(str);
                    if (obj2 instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj2;
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            Object obj3 = jSONArray.get(i);
                            if (Intrinsics.e(obj3.toString(), str2)) {
                                return true;
                            }
                            Intrinsics.g(obj3);
                            if (b(str, str2, obj3)) {
                                return true;
                            }
                        }
                    } else if (Intrinsics.e(obj2.toString(), str2)) {
                        return true;
                    }
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    Object obj4 = jSONObject.get(itKeys.next());
                    Intrinsics.i(obj4, "get(...)");
                    if (b(str, str2, obj4)) {
                        return true;
                    }
                }
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj;
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    Object obj5 = jSONArray2.get(i2);
                    Intrinsics.i(obj5, "get(...)");
                    if (b(str, str2, obj5)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final boolean a(JSONObject jsonObject, String targetKey, String targetValue) {
            return b(targetKey, targetValue, jsonObject);
        }

        public final EnumC0700e c(c chatMessageType, JSONObject attachment) {
            Object objB;
            Object objB2;
            switch (chatMessageType == null ? -1 : C0039a.a[chatMessageType.ordinal()]) {
                case 1:
                    return EnumC0700e.PHOTO;
                case 2:
                    return EnumC0700e.MULTI_PHOTO;
                case 3:
                    return EnumC0700e.TEXT;
                case 4:
                    return EnumC0700e.LINK;
                case 5:
                    return EnumC0700e.SCHEDULE;
                case 6:
                    return EnumC0700e.VOTE;
                case 7:
                    return EnumC0700e.LOCATION;
                case 8:
                    return EnumC0700e.PROFILE;
                case 9:
                    return EnumC0700e.VIDEO;
                case 10:
                    return EnumC0700e.FILE;
                case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                    return EnumC0700e.CONTACT;
                case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                    return EnumC0700e.AUDIO;
                case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                    return EnumC0700e.SHARP_SEARCH;
                case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                    return EnumC0700e.POST;
                case 15:
                    return EnumC0700e.POST_FOR_OPEN_LINK;
                case 16:
                    return EnumC0700e.VOTE_FOR_OPEN_LINK;
                case 17:
                    return EnumC0700e.SCHEDULE_FOR_OPEN_LINK;
                case 18:
                    return EnumC0700e.ALIM_TALK;
                case 19:
                    if (attachment != null) {
                        try {
                            Result.Companion companion = Result.D;
                            objB = Result.b(Boolean.valueOf(a(attachment, "SID", "talkprofile")));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.D;
                            objB = Result.b(ResultKt.a(th));
                        }
                        Boolean bool = Boolean.FALSE;
                        if (Result.g(objB)) {
                            objB = bool;
                        }
                        if (((Boolean) objB).booleanValue()) {
                            return EnumC0700e.POST;
                        }
                        break;
                    }
                    return EnumC0700e.LEVERAGE;
                case 20:
                    if (attachment != null) {
                        try {
                            Result.Companion companion3 = Result.D;
                            objB2 = Result.b(Boolean.valueOf(a(attachment, "SID", "shortform")));
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.D;
                            objB2 = Result.b(ResultKt.a(th2));
                        }
                        Boolean bool2 = Boolean.FALSE;
                        if (Result.g(objB2)) {
                            objB2 = bool2;
                        }
                        if (((Boolean) objB2).booleanValue()) {
                            return EnumC0700e.SHORT_FORM;
                        }
                        break;
                    }
                    return EnumC0700e.UNIVERSAL;
                default:
                    return EnumC0700e.OTHER;
            }
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ EnumC0700e[] $values() {
        return new EnumC0700e[]{TEXT, PHOTO, VIDEO, CONTACT, AUDIO, LINK, SCHEDULE, VOTE, LOCATION, PROFILE, FILE, SHARP_SEARCH, POST, MULTI_PHOTO, LEVERAGE, ALIM_TALK, SCHEDULE_FOR_OPEN_LINK, VOTE_FOR_OPEN_LINK, POST_FOR_OPEN_LINK, SHORT_FORM, UNIVERSAL, OTHER};
    }

    static {
        EnumC0700e[] enumC0700eArr$values = $values();
        $VALUES = enumC0700eArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC0700eArr$values);
        INSTANCE = new Companion(null);
    }

    private EnumC0700e(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<EnumC0700e> getEntries() {
        return $ENTRIES;
    }

    public static EnumC0700e valueOf(String str) {
        return (EnumC0700e) Enum.valueOf(EnumC0700e.class, str);
    }

    public static EnumC0700e[] values() {
        return (EnumC0700e[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
