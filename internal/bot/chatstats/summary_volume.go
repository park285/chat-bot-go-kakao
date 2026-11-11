package chatstats

import (
	"cmp"
	"slices"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
)

func renderChatVolumeReply(resp *iris.StatsResponse) string {
	if resp == nil || len(resp.TopMembers) == 0 {
		return "최근 7일 채팅량 Top 10\n\n집계된 채팅이 없습니다."
	}

	members := slices.Clone(resp.TopMembers)
	slices.SortStableFunc(members, func(a, b iris.MemberStats) int {
		return cmp.Compare(b.MessageCount, a.MessageCount)
	})

	if len(members) > 10 {
		members = members[:10]
	}

	var b strings.Builder

	b.WriteString("최근 7일 채팅량 Top 10\n")
	b.WriteString("총 ")
	b.WriteString(strconv.Itoa(resp.TotalMessages))
	b.WriteString("건 · 참여 ")
	b.WriteString(strconv.Itoa(resp.ActiveMembers))
	b.WriteString("명\n\n")

	for i, member := range members {
		b.WriteString(strconv.Itoa(i + 1))
		b.WriteString(". ")
		b.WriteString(memberStatsDisplayName(member))
		b.WriteString(" - ")
		b.WriteString(strconv.Itoa(member.MessageCount))
		b.WriteString("건")

		if i < len(members)-1 {
			b.WriteByte('\n')
		}
	}

	return b.String()
}

func memberStatsDisplayName(member iris.MemberStats) string {
	if member.Nickname != nil {
		if nickname := profile.DisplayNickname(*member.Nickname); nickname != "" {
			return nickname
		}
	}

	return "user:" + strconv.FormatInt(member.UserID, 10)
}
