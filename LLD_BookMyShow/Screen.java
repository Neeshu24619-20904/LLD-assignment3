class Screen {
    private String screenId;
    private ScreenType screenType;

    public Screen(String screenId, ScreenType screenType) {
        this.screenId = screenId;
        this.screenType = screenType;
    }

    public ScreenType getScreenType() {
        return screenType;
    }

    public String getScreenId() {
        return screenId;
    }
}