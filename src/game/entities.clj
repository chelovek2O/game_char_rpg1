(ns game.entities
  (:require [game.core :as core]))

(defn attack
  "Персонаж атакует другого персонажа"
  [attacker target]
  (let [damage (:strength attacker)]
    (core/update-character target :health - damage)))

(defn heal
  "Персонаж лечится за ману"
  [character heal-amount mana-cost]
  (if (>= (:mana character) mana-cost)
    (core/update-character character
      :health + heal-amount
      :mana - mana-cost)
    character))

(defn add-to-inventory
  "Добавляет предмет в инвентарь"
  [character item]
  (update character :inventory conj item))

(defn remove-from-inventory
  "Удаляет предмет из инвентаря"
  [character item]
  (update character :inventory disj item))

(defn is-alive?
  "Проверка жив ли персонаж"
  [character]
  (> (:health character) 0))