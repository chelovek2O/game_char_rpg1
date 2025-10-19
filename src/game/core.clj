(ns game.core)

;;             \/ - прикольная ошибка java не любит  Character так что надо было везде менять переменные
(defrecord GameCharacter [health mana strength inventory])

(defn create-character
  "Создает нового персонажа с базовыми характеристиками"
  [& {:keys [health mana strength inventory]
      :or {health 100 mana 50 strength 10 inventory #{}}}]
  (->GameCharacter health mana strength inventory))

(defn update-character
  "Обновляет состояние персонажа иммутабельным способом"
  [character & updates]
  (reduce (fn [char [attr f & args]]
            (update char attr #(apply f % args)))
          character
          (partition 3 updates)))