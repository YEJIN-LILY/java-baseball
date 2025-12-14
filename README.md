# 날씨 조회
## 진행 방법
* 날씨 조회 요구사항을 파악한다.
* 요구사항에 대한 구현을 완료한 후 자신의 github 아이디에 해당하는 브랜치에 Pull Request(이하 PR)를 통해 과제를 제출한다.

## 과제 제출 과정
* [과제 제출 방법](https://github.com/next-step/nextstep-docs/tree/master/precourse)

## 기능 요구 사항
### Controller
- input
  - 도시 이름 (ex. Seoul, Tokyo 등의 영문명) : city
- output
  - 현재 온도 : temperature
  - 체감 온도 : apparentTemperature
  - 하늘 상태(맑음, 흐림 등) : weatherCode
  - 습도 : relativeHumidity
  - 한 줄 요약 : summary

### Service
- getLocation(String city)
  - [open-meteo](https://geocoding-api.open-meteo.com/v1/search?name=seoul&count=1&language=en&format=json)
      - Double latitude
      - Double longitude
- getWeatherInfo(Double latitude, Double longitude)
  - [open-meteo](https://api.open-meteo.com/v1/forecast?latitude=52.52&longitude=13.41&hourly=temperature_2m&current=relative_humidity_2m,apparent_temperature,temperature_2m,weather_code)
    - Double temperature
    - Double apparentTemperature
    - Integer weatherCode
    - Double relativeHumidity
- getSummary(String city, DTO weatherInfo)
  - The temperature of {city} is {weatherInfo.getTemperature()}, apparent temperature is {weatherInfo.getApparentTemperature()}, and the weather is {getDescription(weatherInfo.getWeatherCode())}
- 생성자
  - description.json
  - Map<Integer, WeatherEntry> weatherMap 생성
- getDescription(Integer weatherCode)
  - weatherMap.get(weatherCode)