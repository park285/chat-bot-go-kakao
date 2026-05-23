package types

type UserChatSettings struct {
	Model       string
	Temperature *float64
}

type UserChatSettingsPatch struct {
	Model            *string
	Temperature      *float64
	ClearModel       bool
	ClearTemperature bool
}
